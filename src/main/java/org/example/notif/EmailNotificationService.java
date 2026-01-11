package org.example.notif;

import java.util.Random;

public class EmailNotificationService implements NotificationService{
    @Override
    public void sendNotification(String message) {
        Random random = new Random();
        int clientId = random.nextInt(999999);
        IO.println("Client : "+clientId+" has been notified via email : "+message);
    }
}
