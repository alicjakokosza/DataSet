package Wykres;

import java.util.Objects;

/**
 * Przechowuje tekstowy kod określający sposób wyświetlania zestawu danych.
 */
public final class Code {
    // Nie zmieniana wartość kodu; obiekt Code jest niemutowalny.
    private final String codeString;

    /**
     * Tworzy kod wyglądu z podanego tekstu.
     *
     * @param codeString tekst opisujący wygląd wykresu
     * @throws NullPointerException gdy codeString ma wartość {@code null}
     */
    public Code(String codeString) {
        this.codeString = Objects.requireNonNull(codeString, "codeString must not be null");
    }

    /**
     * Zwraca tekstowy kod wyglądu.
     *
     * @return zapisany ciąg znaków
     */
    public String getCodeString() {
        return codeString;
    }
}
