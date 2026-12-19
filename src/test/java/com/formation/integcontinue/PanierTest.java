package com.formation.integcontinue;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class PanierTest {

    private final Panier panier = new Panier(new BigDecimal("20"));

    @Test
    void calculeLeTotalTtc() {
        panier.ajouter(new BigDecimal("50.00"), 2);
        assertEquals(new BigDecimal("120.00"), panier.totalTtc());
    }

    @Test
    void unPanierVideVautZero() {
        assertEquals(new BigDecimal("0.00"), panier.totalTtc());
    }

    @Test
    void refuseUneQuantiteNulle() {
        assertThrows(IllegalArgumentException.class, () -> panier.ajouter(BigDecimal.TEN, 0));
    }
}
