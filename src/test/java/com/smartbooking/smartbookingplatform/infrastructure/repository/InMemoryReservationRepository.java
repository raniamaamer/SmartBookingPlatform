package com.smartbooking.smartbookingplatform.infrastructure.repository;

import com.smartbooking.smartbookingplatform.domain.model.Reservation;
import com.smartbooking.smartbookingplatform.domain.repository.ReservationRepository;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class InMemoryReservationRepository implements ReservationRepository {
    private final Map<String, List<Reservation>> storage = new HashMap<>();

    public void save(Reservation r) {
        storage.computeIfAbsent(r.getClient().getId(), k -> new ArrayList<>()).add(r);
    }

    public List<Reservation> findByUserId(String userId) {
        return storage.getOrDefault(userId, List.of());
    }
}