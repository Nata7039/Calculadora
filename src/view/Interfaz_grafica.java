package view;

import javax.swing.SwingUtilities;

public class Interfaz_grafica {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Calculadora();
        });
    }
}
