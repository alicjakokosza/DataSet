package Wykres;

import java.util.Objects;

/**
 * Przechowuje niemutowalny zbiór wartości liczbowych wraz z ich wartościami
 * minimalną i maksymalną.
 */
public final class Values {
    // Kopia tablicy wejściowej chroniąca obiekt przed zmianami z zewnątrz.
    private final double[] values;
    private final double max;
    private final double min;

    /**
     * Tworzy zbiór wartości i oblicza jego zakres.
     *
     * @param values niepusta tablica skończonych liczb
     * @throws NullPointerException gdy values ma wartość {@code null}
     * @throws IllegalArgumentException gdy tablica jest pusta lub zawiera
     *                                  nieskończoność albo wartość NaN
     */
    public Values(double[] values) {
        Objects.requireNonNull(values, "values must not be null");
        if (values.length == 0) {
            throw new IllegalArgumentException("values must not be empty");
        }

        this.values = values.clone();
        double calculatedMax = this.values[0];
        double calculatedMin = this.values[0];
        for (double value : this.values) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("values must all be finite numbers");
            }
            if (value > calculatedMax) {
                calculatedMax = value;
            }
            if (value < calculatedMin) {
                calculatedMin = value;
            }
        }
        this.max = calculatedMax;
        this.min = calculatedMin;
    }

    /**
     * Zwraca liczbę wartości w zbiorze.
     *
     * @return rozmiar zbioru
     */
    public int size() {
        return values.length;
    }

    /**
     * Zwraca wartość o podanym indeksie.
     *
     * @param index indeks liczony od zera
     * @return wartość z tablicy
     * @throws ArrayIndexOutOfBoundsException gdy indeks jest poza zakresem
     */
    public double get(int index) {
        return values[index];
    }

    /**
     * Zwraca kopię wszystkich wartości.
     *
     * @return nowa tablica zawierająca wartości zbioru
     */
    public double[] toArray() {
        return values.clone();
    }

    /**
     * Zwraca największą wartość w zbiorze.
     *
     * @return maksimum
     */
    public double getMax() {
        return max;
    }

    /**
     * Zwraca najmniejszą wartość w zbiorze.
     *
     * @return minimum
     */
    public double getMin() {
        return min;
    }
}
