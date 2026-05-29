package Figuras;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class VentanaCilindro extends JFrame implements ActionListener {

    private Container contenedor;
    private JLabel etiquetaRadio, etiquetaAltura, etiquetaVolumen, etiquetaSuperficie;
    private JTextField campoRadio, campoAltura;
    private JButton botonCalcular;

    public VentanaCilindro() {
        iniciarComponentes();
        setTitle("Cilindro");
        setSize(280, 210);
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

        etiquetaAltura = new JLabel("Altura (cms):");
        etiquetaAltura.setBounds(20, 50, 100, 25);
        campoAltura = new JTextField();
        campoAltura.setBounds(120, 50, 120, 25);

        botonCalcular = new JButton("Calcular");
        botonCalcular.setBounds(90, 85, 100, 25);
        botonCalcular.addActionListener(this);

        etiquetaVolumen = new JLabel("Volumen (cm3):");
        etiquetaVolumen.setBounds(20, 120, 220, 25);

        etiquetaSuperficie = new JLabel("Superficie (cm2):");
        etiquetaSuperficie.setBounds(20, 145, 220, 25);

        contenedor.add(etiquetaRadio);
        contenedor.add(campoRadio);
        contenedor.add(etiquetaAltura);
        contenedor.add(campoAltura);
        contenedor.add(botonCalcular);
        contenedor.add(etiquetaVolumen);
        contenedor.add(etiquetaSuperficie);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == botonCalcular) {
            try {
                double radio = Double.parseDouble(campoRadio.getText());
                double altura = Double.parseDouble(campoAltura.getText());

                Cilindro cilindro = new Cilindro(radio, altura);

                etiquetaVolumen.setText("Volumen (cm3): " + String.format("%.2f", cilindro.getVolumen()));
                etiquetaSuperficie.setText("Superficie (cm2): " + String.format("%.2f", cilindro.getSuperficie()));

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