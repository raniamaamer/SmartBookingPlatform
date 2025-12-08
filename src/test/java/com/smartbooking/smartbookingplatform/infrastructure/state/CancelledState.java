// CancelledState.java
package com.smartbooking.smartbookingplatform.infrastructure.state;

import com.smartbooking.smartbookingplatform.domain.model.Reservation;
import com.smartbooking.smartbookingplatform.domain.model.ReservationState;
import lombok.Data;

@Data
public class CancelledState implements ReservationState {
    public ReservationState confirm(Reservation r) {
        throw new IllegalStateException("Réservation annulée – impossible de confirmer.");
    }
    public ReservationState cancel(Reservation r) {
        System.out.println("Réservation déjà annulée.");
        return this;
    }
}