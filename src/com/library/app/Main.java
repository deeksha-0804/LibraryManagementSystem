package com.library.app;

import com.library.model.Book;
import com.library.model.Library;
import com.library.model.Member;
import com.library.model.StudentMember;
import com.library.model.StaffMember;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        Book book1 = new Book("B101", "Java Basics", "James");
        Book book2 = new Book("B102", "Python Programming", "John");
        Book book3 = new Book("B103", "Database Systems", "Robert");
        Book book4 = new Book("B104", "Data Structures", "Martin");
        Book book5 = new Book("B105", "Operating Systems", "William");
        Book book6 = new Book("B106", "Computer Networks", "Andrew");
        Book book7 = new Book("B107", "Software Engineering", "David");

        Member student = new StudentMember("M101", "Deeksha");
        Member staff = new StaffMember("M102", "Priya");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        library.addBook(book5);
        library.addBook(book6);
        library.addBook(book7);

        library.addMember(student);
        library.addMember(staff);

        System.out.println("\n===== STUDENT BORROWING =====");

        library.borrowBook(book1, student);
        library.borrowBook(book2, student);
        library.borrowBook(book3, student);
        library.borrowBook(book4, student);

        System.out.println("\n===== STUDENT RETURNING BOOKS =====");

        library.returnBook(book1, student);
        library.returnBook(book2, student);
        library.returnBook(book3, student);

        System.out.println("\n===== STAFF BORROWING =====");

        library.borrowBook(book1, staff);
        library.borrowBook(book2, staff);
        library.borrowBook(book3, staff);
        library.borrowBook(book4, staff);
        library.borrowBook(book5, staff);

        System.out.println("\n===== STAFF LIMIT TEST =====");

        library.borrowBook(book6, staff);

        System.out.println("\n===== FINAL BOOK STATUS =====");

        library.displayBooks();

        System.out.println("\n===== MEMBER LOANS =====");

        library.displayMemberLoans(student);
        library.displayMemberLoans(staff);
    }
}