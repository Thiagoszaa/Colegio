package javaapplication1;

import javaapplication1.view.inicial;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class JavaApplication1 {

public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        JFrame janela = new JFrame("Colégio Visão");

        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setContentPane(new inicial());
        janela.setSize(1000, 650);
        janela.setResizable(false);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    });
}
}