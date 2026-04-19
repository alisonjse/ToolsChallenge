package br.com.toolschallenge.utils;

public class CardUtils {

    private CardUtils() {
    }

    public static String maskCard(String card) {
        if (card == null || card.length() < 16) {
            throw new IllegalArgumentException("Número de cartão inválido para mascarar");
        }
        return card.substring(0, 4) + "********" + card.substring(card.length() - 4);
    }
}

