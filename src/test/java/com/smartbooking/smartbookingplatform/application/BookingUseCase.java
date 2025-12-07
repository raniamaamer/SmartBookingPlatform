package com.smartbooking.smartbookingplatform.application;

import com.smartbooking.smartbookingplatform.domain.model.*;
import com.smartbooking.smartbookingplatform.domain.repository.ReservationRepository;
import com.smartbooking.smartbookingplatform.domain.service.NotificationObserver;
import com.smartbooking.smartbookingplatform.infrastructure.notification.EmailService;
import com.smartbooking.smartbookingplatform.infrastructure.notification.SMSService;
import com.smartbooking.smartbookingplatform.infrastructure.payment.PaymentStrategy;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingUseCase {

    private final ReservationRepository reservationRepository;
    private final NotificationObserver[] observers = {
        new EmailService(),
        new SMSService()
    };

    public BookingUseCase(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    /**
     * Crée et confirme une réservation après paiement.
     */
    public Reservation book(
        String reservationId,
        Client client,
        Provider provider,
        ServiceOffering service,
        LocalDateTime slot,
        PaymentStrategy payment
    ) {
        // 1. Créer la réservation (état initial : PENDING)
        Reservation reservation = new Reservation(reservationId, client, provider, service, slot);

        // 2. Effectuer le paiement
        payment.pay(reservation.getTotal());

        // 3. Confirmer la réservation (change l'état en CONFIRMED)
        reservation.confirm();

        // 4. Sauvegarder dans le repository
        reservationRepository.save(reservation);

        // 5. Notifier l'utilisateur
        notifyObservers("Réservation " + reservationId + " confirmée pour " + client.getEmail());

        return reservation;
    }

    /**
     * Annule une réservation existante.
     */
    public void cancel(Reservation reservation) {
        reservation.cancel();
        notifyObservers("Réservation " + reservation.getId() + " a été annulée.");
    }

    /**
     * Retourne l'historique des réservations d'un client.
     */
    public List<Reservation> getReservationHistory(String clientId) {
        return reservationRepository.findByUserId(clientId);
    }

    private void notifyObservers(String message) {
        for (NotificationObserver observer : observers) {
            observer.update(message);
        }
    }
}