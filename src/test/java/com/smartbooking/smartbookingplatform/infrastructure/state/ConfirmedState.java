package com.smartbooking.smartbookingplatform.infrastructure.state;

import com.smartbooking.smartbookingplatform.domain.model.Reservation;
import com.smartbooking.smartbookingplatform.domain.model.ReservationState;
import lombok.Data; // ← Ajoutez cette ligne

@Data // ← Ajoutez cette annotation
public class ConfirmedState implements ReservationState {
    public ReservationState confirm(Reservation r) {
        throw new IllegalStateException("Déjà confirmée.");
    }
    public ReservationState cancel(Reservation r) {
        System.out.println("🔄 Réservation annulée après confirmation.");
        return new CancelledState();
    }
}