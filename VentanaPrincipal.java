package Figuras;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private Container contenedor;
    private JButton botonCilindro, botonEsfera, botonPiramide;

    public VentanaPrincipal() {
        iniciarComponentes();
        setTitle("Figuras");
        setSize(350, 160);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void iniciarComponentes() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        botonCilindro = new JButton("Cilindro");
        botonCilindro.setBounds(35, 50, 90, 25);
        botonCilindro.addActionListener(this);

        botonEsfera = new JButton("Esfera");
        botonEsfera.setBounds(130, 50, 90, 25);
        botonEsfera.addActionListener(this);

        botonPiramide = new JButton("Pirámide");
        botonPiramide.setBounds(225, 50, 90, 25);
        botonPiramide.addActionListener(this);

        contenedor.add(botonCilindro);
        contenedor.add(botonEsfera);
        contenedor.add(botonPiramide);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == botonCilindro) {
            VentanaCilindro ventana = new VentanaCilindro();
            ventana.setVisible(true);
        }

        if (evento.getSource() == botonEsfera) {
            VentanaEsfera ventana = new VentanaEsfera();
            ventana.setVisible(true);
        }

        if (evento.getSource() == botonPiramide) {
            VentanaPiramide ventana = new VentanaPiramide();
            ventana.setVisible(true);
        }
    }
}