package com.smartbooking.smartbookingplatform.infrastructure.notification;

import com.smartbooking.smartbookingplatform.domain.service.NotificationObserver;
import org.springframework.stereotype.Service;

@Service
public class EmailService implements NotificationObserver {
    public void update(String message) {
        System.out.println("📧 Email: " + message);
    }
}