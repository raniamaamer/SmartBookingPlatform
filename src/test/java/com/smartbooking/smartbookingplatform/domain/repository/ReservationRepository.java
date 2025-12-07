package com.smartbooking.smartbookingplatform.domain.repository;
import com.smartbooking.smartbookingplatform.domain.model.Reservation;
import java.util.List;

public interface ReservationRepository {
    void save(Reservation r);
    List<Reservation> findByUserId(String userId);
}