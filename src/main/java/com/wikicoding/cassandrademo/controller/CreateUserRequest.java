package com.wikicoding.cassandrademo.controller;

public class CreateUserRequest {
    private final String firstName;

    public CreateUserRequest(String firstName) {
        this.firstName = firstName;
    }

    public String getFirstName() {
        return firstName;
    }
}
