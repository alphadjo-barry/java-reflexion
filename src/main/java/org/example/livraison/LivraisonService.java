package org.example.livraison;

import java.io.IOException;

public interface LivraisonService {
    void livraison(String clientId, int quantity, double distance) throws IOException, ClassNotFoundException;
}
