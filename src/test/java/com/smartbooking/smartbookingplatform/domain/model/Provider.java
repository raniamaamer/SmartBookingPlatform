package com.smartbooking.smartbookingplatform.domain.model;

public class Provider extends User {
    public Provider(String id, String email) { super(id, email); }
    public String getRole() { return "PROVIDER"; }
    public void performAction() { System.out.println("Prestataire gère ses créneaux."); }
}