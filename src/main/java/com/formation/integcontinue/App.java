package com.formation.integcontinue;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;

/** Point d'entrée : affiche le message de la semaine 1 et un exemple de calcul. */
public class App {

    static String lireMessage() throws IOException {
        try (InputStream flux = App.class.getResourceAsStream("/message.txt")) {
            if (flux == null) {
                throw new IOException("Ressource message.txt introuvable");
            }
            return new String(flux.readAllBytes(), StandardCharsets.UTF_8).strip();
        }
    }

    public static void main(String[] args) throws IOException {
        Panier panier = new Panier(new BigDecimal("20"));
        panier.ajouter(new BigDecimal("50.00"), 2);
        System.out.println(lireMessage());
        System.out.println("Total TTC : " + panier.totalTtc());
    }
}
