package com.smartbooking.smartbookingplatform.interfaces.controller;

import com.smartbooking.smartbookingplatform.application.BookingUseCase;
import com.smartbooking.smartbookingplatform.domain.model.Client;
import com.smartbooking.smartbookingplatform.domain.model.Provider;
import com.smartbooking.smartbookingplatform.domain.model.Reservation;
import com.smartbooking.smartbookingplatform.domain.model.ServiceOffering;
import com.smartbooking.smartbookingplatform.domain.repository.ServiceRepository;
import com.smartbooking.smartbookingplatform.infrastructure.payment.CreditCardPayment;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class BookingController {
    private final BookingUseCase bookingUseCase;
    private final CreditCardPayment creditCardPayment;
    private final ServiceRepository serviceRepository; // ← Interface, pas implémentation

    public BookingController(
        BookingUseCase bookingUseCase,
        CreditCardPayment creditCardPayment,
        ServiceRepository serviceRepository // ← injection par interface
    ) {
        this.bookingUseCase = bookingUseCase;
        this.creditCardPayment = creditCardPayment;
        this.serviceRepository = serviceRepository;
    }


    // ✅ Endpoint de test
    @GetMapping("/test")
    public String test() {
        return "✅ SmartBooking Platform fonctionne !";
    }

    // ✅ 1. Réservation de service
    @PostMapping("/book")
    public String book() {
        // Données simulées (dans une vraie app, on les récupérerait via JSON)
        Client client = new Client("C1", "client@example.com");
        Provider provider = new Provider("P1", "pro@example.com");
        ServiceOffering service = new ServiceOffering("S1", "Coiffure Homme", "Coiffure", 35.0);
        LocalDateTime slot = LocalDateTime.now().plusHours(2);

        Reservation r = bookingUseCase.book(
            UUID.randomUUID().toString(),
            client,
            provider,
            service,
            slot,
            creditCardPayment
        );

        return "✅ Réservation créée : " + r.getId();
    }

    // ✅ 6. Recherche et filtres (par catégorie)
    @GetMapping("/services")
    public List<ServiceOffering> searchServices(@RequestParam String category) {
        return serviceRepository.findByCategory(category);
    }

    // ✅ 7. Historique des réservations
    @GetMapping("/history/{clientId}")
    public List<Reservation> getReservationHistory(@PathVariable String clientId) {
        return bookingUseCase.getReservationHistory(clientId);
    }
}