package com.smartbooking.smartbookingplatform.domain.model;

public abstract class User {
    protected String id;
    protected String email;

    public User(String id, String email) {
        this.id = id;
        this.email = email;
    }

    public String getId() { return id; }
    public String getEmail() { return email; }
    public abstract String getRole();
    public abstract void performAction();
}