package com.smartbooking.smartbookingplatform.domain.repository;

import com.smartbooking.smartbookingplatform.domain.model.ServiceOffering;
import java.util.List;

public interface ServiceRepository {
    List<ServiceOffering> findByCategory(String category);
}