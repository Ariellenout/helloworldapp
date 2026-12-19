package com.formation.integcontinue;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Calcule le total TTC d'un panier. */
public class Panier {

    private final BigDecimal tauxTva;
    private BigDecimal totalHt = BigDecimal.ZERO;

    /** @param tauxTva taux de TVA en pourcentage, par exemple 20 pour 20 % */
    public Panier(BigDecimal tauxTva) {
        if (tauxTva.signum() < 0) {
            throw new IllegalArgumentException("Le taux de TVA ne peut pas être négatif");
        }
        this.tauxTva = tauxTva;
    }

    public void ajouter(BigDecimal prixHt, int quantite) {
        if (prixHt.signum() < 0 || quantite <= 0) {
            throw new IllegalArgumentException("Prix ou quantité invalide");
        }
        totalHt = totalHt.add(prixHt.multiply(BigDecimal.valueOf(quantite)));
    }

    public BigDecimal totalTtc() {
        BigDecimal tva = totalHt.multiply(tauxTva).divide(BigDecimal.valueOf(100));
        return totalHt.add(tva).setScale(2, RoundingMode.HALF_UP);
    }
}
