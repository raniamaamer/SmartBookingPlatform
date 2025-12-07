package com.smartbooking.smartbookingplatform.domain.model;

public interface ReservationState {
    ReservationState confirm(Reservation r);
    ReservationState cancel(Reservation r);
}