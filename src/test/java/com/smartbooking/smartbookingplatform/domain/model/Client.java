package com.smartbooking.smartbookingplatform.domain.model;

public class Client extends User {
    public Client(String id, String email) { super(id, email); }
    public String getRole() { return "CLIENT"; }
    public void performAction() { System.out.println("Client effectue une réservation."); }
}