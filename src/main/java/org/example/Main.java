package org.example;

import org.example.livraison.LivraisonService;
import org.example.utils.ReflectionUtil;

import java.util.logging.Level;
import java.util.logging.Logger;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    static void main() {

        try{
            Class<?> clazz = Class.forName(ReflectionUtil.getNotificationClass("class.livraison"));
            LivraisonService livraisonService = (LivraisonService) clazz.getDeclaredConstructor().newInstance();
            livraisonService.livraison("994232F", 9, 35);
        }
        catch (Exception e){
           LOGGER.log(Level.SEVERE, "Une erreur est survenue lors de l'initialisation du service", e);
        }
    }
}
