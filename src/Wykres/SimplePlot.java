package Wykres;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;
import java.util.List;

public class SimplePlot extends JPanel {
    final List<DataSet> dataSets = new LinkedList<>();
    }

    addDataSet(double[] x, double[] y, String codeString) {
    dataSets.add(new DataSet(x, y, codeString));
}

    public void clearDataSets() {
    dataSets.clear();
}

}
