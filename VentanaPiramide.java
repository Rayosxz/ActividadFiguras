package Figuras;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class VentanaPiramide extends JFrame implements ActionListener {

    private Container contenedor;
    private JLabel etiquetaBase, etiquetaAltura, etiquetaApotema, etiquetaVolumen, etiquetaSuperficie;
    private JTextField campoBase, campoAltura, campoApotema;
    private JButton botonCalcular;

    public VentanaPiramide() {
        iniciarComponentes();
        setTitle("Pirámide");
        setSize(300, 240);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void iniciarComponentes() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        etiquetaBase = new JLabel("Base (cms):");
        etiquetaBase.setBounds(20, 20, 100, 25);
        campoBase = new JTextField();
        campoBase.setBounds(120, 20, 120, 25);

        etiquetaAltura = new JLabel("Altura (cms):");
        etiquetaAltura.setBounds(20, 50, 100, 25);
        campoAltura = new JTextField();
        campoAltura.setBounds(120, 50, 120, 25);

        etiquetaApotema = new JLabel("Apotema (cms):");
        etiquetaApotema.setBounds(20, 80, 100, 25);
        campoApotema = new JTextField();
        campoApotema.setBounds(120, 80, 120, 25);

        botonCalcular = new JButton("Calcular");
        botonCalcular.setBounds(95, 115, 100, 25);
        botonCalcular.addActionListener(this);

        etiquetaVolumen = new JLabel("Volumen (cm3):");
        etiquetaVolumen.setBounds(20, 155, 240, 25);

        etiquetaSuperficie = new JLabel("Superficie (cm2):");
        etiquetaSuperficie.setBounds(20, 180, 240, 25);

        contenedor.add(etiquetaBase);
        contenedor.add(campoBase);
        contenedor.add(etiquetaAltura);
        contenedor.add(campoAltura);
        contenedor.add(etiquetaApotema);
        contenedor.add(campoApotema);
        contenedor.add(botonCalcular);
        contenedor.add(etiquetaVolumen);
        contenedor.add(etiquetaSuperficie);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == botonCalcular) {
            try {
                double base = Double.parseDouble(campoBase.getText());
                double altura = Double.parseDouble(campoAltura.getText());
                double apotema = Double.parseDouble(campoApotema.getText());

                Piramide piramide = new Piramide(base, altura, apotema);

                etiquetaVolumen.setText("Volumen (cm3): " + String.format("%.2f", piramide.getVolumen()));
                etiquetaSuperficie.setText("Superficie (cm2): " + String.format("%.2f", piramide.getSuperficie()));

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Campo nulo o error en formato de número",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}