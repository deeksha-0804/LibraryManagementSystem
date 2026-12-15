package com.library.model;

public class StudentMember extends Member {

    public StudentMember(String memberId, String name) {
        super(memberId, name);
    }

    @Override
    public int maxBooks() {
        return 3;
    }
}