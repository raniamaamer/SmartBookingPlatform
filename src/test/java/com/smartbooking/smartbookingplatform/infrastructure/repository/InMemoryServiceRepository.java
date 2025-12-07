package com.smartbooking.smartbookingplatform.infrastructure.repository;

import com.smartbooking.smartbookingplatform.domain.model.ServiceOffering;
import com.smartbooking.smartbookingplatform.domain.repository.ServiceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

@Repository // ⭐️ Cette annotation est ESSENTIELLE
public class InMemoryServiceRepository implements ServiceRepository {

    private final List<ServiceOffering> services = new ArrayList<>();

    public InMemoryServiceRepository() {
        // Données initiales pour la démo
        services.add(new ServiceOffering("S1", "Coiffure Homme", "Coiffure", 35.0));
        services.add(new ServiceOffering("S2", "Coiffure Femme", "Coiffure", 45.0));
        services.add(new ServiceOffering("S3", "Nettoyage Appartement", "Ménage", 60.0));
        services.add(new ServiceOffering("S4", "Séance Coaching", "Coaching", 80.0));
    }

    @Override
    public List<ServiceOffering> findByCategory(String category) {
        return services.stream()
            .filter(s -> s.getCategory().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }
}