package Wykres;

import java.util.Objects;

/**
 * Łączy kod wyglądu z równolicznymi seriami wartości X i Y.
 */
public final class DataSet {
    // Właściwy stan zestawu danych jest przechowywany przez obiekty niemutowalne.
    private final Code code;
    private final Values x;
    private final Values y;

    /**
     * Tworzy zestaw danych z domyślnym kodem wyglądu.
     *
     * @param x wartości osi X
     * @param y wartości osi Y
     */
    public DataSet(double[] x, double[] y) {
        this(x, y, "k-");
    }

    /**
     * Tworzy zestaw danych z wartościami osi oraz kodem wyglądu.
     *
     * @param x wartości osi X
     * @param y wartości osi Y
     * @param codeString tekst określający wygląd wykresu
     * @throws NullPointerException gdy x, y lub codeString ma wartość {@code null}
     * @throws IllegalArgumentException gdy serie X i Y mają różne długości,
     *                                  są puste lub zawierają nieprawidłowe liczby
     */
    public DataSet(double[] x, double[] y, String codeString) {
        Objects.requireNonNull(x, "x must not be null");
        Objects.requireNonNull(y, "y must not be null");
        if (x.length != y.length) {
            throw new IllegalArgumentException("x and y must contain the same number of values");
        }

        this.code = new Code(codeString);
        this.x = new Values(x);
        this.y = new Values(y);
    }

    /**
     * Zwraca kod określający wygląd zestawu.
     *
     * @return kod wyglądu
     */
    public Code getCode() {
        return code;
    }

    /**
     * Zwraca serię wartości osi X.
     *
     * @return wartości X
     */
    public Values getX() {
        return x;
    }

    /**
     * Zwraca serię wartości osi Y.
     *
     * @return wartości Y
     */
    public Values getY() {
        return y;
    }
}
