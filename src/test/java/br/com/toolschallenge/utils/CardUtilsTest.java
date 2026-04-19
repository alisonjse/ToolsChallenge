package br.com.toolschallenge.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CardUtilsTest {

    @Test
    void deveMascararCartaoValido() {
        String card = "4444123412341234";
        String masked = CardUtils.maskCard(card);
        assertEquals("4444********1234", masked);
    }

    @Test
    void deveLancarExcecaoSeCartaoForNulo() {
        assertThrows(IllegalArgumentException.class, () -> CardUtils.maskCard(null));
    }

    @Test
    void deveLancarExcecaoSeCartaoMenorQue16Digitos() {
        String card = "12345678";
        assertThrows(IllegalArgumentException.class, () -> CardUtils.maskCard(card));
    }
}
