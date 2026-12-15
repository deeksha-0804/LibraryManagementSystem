
package com.library.model;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books;
    private List<Member> members;
    private List<Loan> loans;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        loans = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public void borrowBook(Book book, Member member) {

        if (!book.isAvailable()) {
            System.out.println(book.getTitle() + " is already borrowed.");
            return;
        }

        if (member.getBorrowedBooks() >= member.maxBooks()) {
            System.out.println(member.getName() + " has reached the borrowing limit.");
            return;
        }

        Loan loan = new Loan(book, member);
        loans.add(loan);

        book.setAvailable(false);
        member.setBorrowedBooks(member.getBorrowedBooks() + 1);

        System.out.println(member.getName() + " borrowed " + book.getTitle());
    }

    public void returnBook(Book book, Member member) {

        Loan foundLoan = null;

        for (Loan loan : loans) {
            if (loan.getBook() == book && loan.getMember() == member) {
                foundLoan = loan;
                break;
            }
        }

        if (foundLoan != null) {
            loans.remove(foundLoan);

            book.setAvailable(true);
            member.setBorrowedBooks(member.getBorrowedBooks() - 1);

            System.out.println(member.getName() + " returned " + book.getTitle());

        } else {
            System.out.println("No matching loan found.");
        }
    }

    public void displayBooks() {

        System.out.println("\n--- Library Books ---");

        for (Book book : books) {
            System.out.println(
                    book.getTitle() + " - " +
                            (book.isAvailable() ? "Available" : "Borrowed")
            );
        }
    }

    public void displayMemberLoans(Member member) {

        System.out.println("\n--- Loans of " + member.getName() + " ---");

        boolean found = false;

        for (Loan loan : loans) {
            if (loan.getMember() == member) {
                System.out.println(loan.getBook().getTitle());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No current loans.");
        }
    }
}
