package com.library.model;

public class StaffMember extends Member {

    public StaffMember(String memberId, String name) {
        super(memberId, name);
    }

    @Override
    public int maxBooks() {
        return 5;
    }
}