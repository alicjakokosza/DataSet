package Wykres;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Panel przechowujący zestawy danych, które mogą zostać narysowane jako wykres.
 */
public class SimplePlot extends JPanel {
    // Zestawy dodane do wykresu; kolejność na liście odpowiada kolejności dodawania.
    private final List<DataSet> dataSets = new ArrayList<>();

    /**
     * Dodaje zestaw danych z domyślnym kodem wyglądu.
     */
    public void addDataSet(double[] x, double[] y) {
        addDataSet(x, y, "k-");
    }

    /**
     * Tworzy zestaw z wartości X, Y i kodu wyglądu, a następnie odświeża panel.
     */
    public void addDataSet(double[] x, double[] y, String codeString) {
        // Konstruktor DataSet sprawdza poprawność danych i przechowuje ich kopie.
        dataSets.add(new DataSet(x, y, codeString));
        // Informuje Swing, że układ lub zawartość panelu może wymagać odświeżenia.
        revalidate();
        repaint();
    }

    /**
     * Usuwa wszystkie zestawy danych z wykresu i odświeża panel.
     */
    public void clearDataSets() {
        dataSets.clear();
        revalidate();
        repaint();
    }

    /**
     * Zwraca liczbę zestawów aktualnie przechowywanych przez panel.
     */
    public int getDataSetCount() {
        return dataSets.size();
    }

    /**
     * Zwraca zestaw o podanym indeksie; indeksy zaczynają się od zera.
     */
    public DataSet getDataSet(int index) {
        return dataSets.get(index);
    }

    /**
     * Zwraca niemodyfikowalną kopię listy zestawów, aby wywołujący nie zmieniał
     * wewnętrznego stanu panelu.
     */
    public List<DataSet> getDataSets() {
        return Collections.unmodifiableList(new ArrayList<>(dataSets));
    }
}
