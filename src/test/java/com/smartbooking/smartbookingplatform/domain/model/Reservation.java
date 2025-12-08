package com.smartbooking.smartbookingplatform.domain.model;

import java.time.LocalDateTime;
import com.smartbooking.smartbookingplatform.infrastructure.state.PendingState;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Reservation {
    private String id;
    private Client client;
    private Provider provider;
    private ServiceOffering service;
    private LocalDateTime slot;
    @JsonIgnore // ← Empêche Jackson de sérialiser cet attribut
    private ReservationState state = new PendingState(); 
    
    public Reservation(String id, Client client, Provider provider, ServiceOffering service, LocalDateTime slot) {
        this.id = id;
        this.client = client;
        this.provider = provider;
        this.service = service;
        this.slot = slot;
    }

    public void confirm() { state = state.confirm(this); }
    public void cancel() { state = state.cancel(this); }

    public String getId() { return id; }
    public double getTotal() { return service.getPrice(); }
    public ReservationState getState() { return state; }
    public Client getClient() { return client; }
}