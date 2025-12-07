package com.smartbooking.smartbookingplatform.infrastructure.state;

import com.smartbooking.smartbookingplatform.domain.model.Reservation;
import com.smartbooking.smartbookingplatform.domain.model.ReservationState;
import com.smartbooking.smartbookingplatform.infrastructure.state.ConfirmedState;
import com.smartbooking.smartbookingplatform.infrastructure.state.CancelledState;

public class PendingState implements ReservationState {
    public ReservationState confirm(Reservation r) {
        System.out.println("✅ Réservation confirmée.");
        return new ConfirmedState();
    }
    public ReservationState cancel(Reservation r) {
        System.out.println("❌ Réservation annulée.");
        return new CancelledState();
    }
}