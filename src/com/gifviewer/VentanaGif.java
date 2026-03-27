package com.gifviewer;

import javax.swing.*;
import java.awt.*;

public class VentanaGif extends JFrame {

    private JLabel lblGif;

    public VentanaGif() {
        setTitle("GIF Animado");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        lblGif = new JLabel();
        lblGif.setHorizontalAlignment(SwingConstants.CENTER);
        lblGif.setOpaque(true);
        lblGif.setBackground(Color.BLACK);

        // Cargar el GIF
        java.net.URL url = getClass().getResource("/imagenes/animacion.gif");

        if (url != null) {
            lblGif.setIcon(new ImageIcon(url));
        } else {
            lblGif.setText("No se encontró el GIF");
            lblGif.setForeground(Color.RED);
        }

        add(lblGif, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaGif().setVisible(true));
    }
}