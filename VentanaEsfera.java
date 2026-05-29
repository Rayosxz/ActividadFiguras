package Figuras;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class VentanaEsfera extends JFrame implements ActionListener {

    private Container contenedor;
    private JLabel etiquetaRadio, etiquetaVolumen, etiquetaSuperficie;
    private JTextField campoRadio;
    private JButton botonCalcular;

    public VentanaEsfera() {
        iniciarComponentes();
        setTitle("Esfera");
        setSize(280, 200);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void iniciarComponentes() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        etiquetaRadio = new JLabel("Radio (cms):");
        etiquetaRadio.setBounds(20, 20, 100, 25);
        campoRadio = new JTextField();
        campoRadio.setBounds(120, 20, 120, 25);

        botonCalcular = new JButton("Calcular");
        botonCalcular.setBounds(90, 60, 100, 25);
        botonCalcular.addActionListener(this);

        etiquetaVolumen = new JLabel("Volumen (cm3):");
        etiquetaVolumen.setBounds(20, 100, 220, 25);

        etiquetaSuperficie = new JLabel("Superficie (cm2):");
        etiquetaSuperficie.setBounds(20, 125, 220, 25);

        contenedor.add(etiquetaRadio);
        contenedor.add(campoRadio);
        contenedor.add(botonCalcular);
        contenedor.add(etiquetaVolumen);
        contenedor.add(etiquetaSuperficie);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == botonCalcular) {
            try {
                double radio = Double.parseDouble(campoRadio.getText());

                Esfera esfera = new Esfera(radio);

                etiquetaVolumen.setText("Volumen (cm3): " + String.format("%.2f", esfera.getVolumen()));
                etiquetaSuperficie.setText("Superficie (cm2): " + String.format("%.2f", esfera.getSuperficie()));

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