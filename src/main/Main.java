package main;
import view.TelaInicial;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new TelaInicial().setVisible(true);
        });
    }
}


