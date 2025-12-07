package com.smartbooking.smartbookingplatform.domain.model;

public class Admin extends User {
    public Admin(String id, String email) { super(id, email); }
    public String getRole() { return "ADMIN"; }
    public void performAction() { System.out.println("Admin gère la plateforme."); }
}