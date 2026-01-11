package org.example.livraison;

import org.example.annotation.PostConstruct;
import org.example.annotation.PreDestroy;
import org.example.utils.ReflectionUtil;
import org.example.annotation.Livraison;
import org.example.notif.NotificationService;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

@Livraison(number = "3", street = "émile romanet", city = "Nantes", zipCode = "44000", country = "France")
public class LivraisonServiceImpl implements LivraisonService{

    @PostConstruct(value = "initialisation du service")
    public void init(){
        System.out.println("initialisation du service de livraison....");
    }

    private final NotificationService notificationService;

    public LivraisonServiceImpl() throws IOException, ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        String className = ReflectionUtil.getNotificationClass("class.notif");
        Class<?> clazz = Class.forName(className);
        Constructor<?> constructor = clazz.getDeclaredConstructor();
        constructor.setAccessible(true);
        notificationService = (NotificationService) constructor.newInstance();
    }

    @Override
    public void livraison(String clientId, int quantity, double distance){
        double total_price = quantity * distance;
        String mail = "Your delivery is on the way, total price : "+total_price;
        notificationService.sendNotification(mail);
    }

    @PreDestroy(value = "")
    public void destroy(){
        System.out.println("Nettoyage du service de livraison....");
    }
}
