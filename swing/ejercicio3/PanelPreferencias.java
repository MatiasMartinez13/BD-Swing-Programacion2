import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class PanelPreferencias extends JFrame implements ActionListener {
    private final JLabel lblOpciones;

    public PanelPreferencias() {
        setTitle("Panel de preferencias");
        setSize(430, 160);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        lblOpciones = new JLabel("Opciones seleccionadas: Ninguna");
        JButton btnConfigurar = new JButton("Configurar preferencias");
        btnConfigurar.addActionListener(this);

        panel.add(lblOpciones);
        panel.add(btnConfigurar);
        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        PreferenciasDialog dialogo = new PreferenciasDialog(this);
        dialogo.setVisible(true);
    }

    private void actualizarOpciones(String opciones) {
        lblOpciones.setText("Opciones seleccionadas: " + opciones);
    }

    private class PreferenciasDialog extends JDialog implements ActionListener {
        private final JCheckBox chkModoOscuro;
        private final JCheckBox chkNotificaciones;
        private final JCheckBox chkAutoguardado;

        PreferenciasDialog(JFrame padre) {
            super(padre, "Preferencias", true);
            setSize(320, 180);
            setLocationRelativeTo(padre);
            setLayout(new BorderLayout());

            JPanel panelOpciones = new JPanel(new GridLayout(3, 1));
            chkModoOscuro = new JCheckBox("Modo oscuro");
            chkNotificaciones = new JCheckBox("Notificaciones");
            chkAutoguardado = new JCheckBox("Autoguardado");

            panelOpciones.add(chkModoOscuro);
            panelOpciones.add(chkNotificaciones);
            panelOpciones.add(chkAutoguardado);

            JButton btnAceptar = new JButton("Aceptar");
            btnAceptar.addActionListener(this);

            add(panelOpciones, BorderLayout.CENTER);
            add(btnAceptar, BorderLayout.SOUTH);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            StringBuilder opciones = new StringBuilder();
            agregarSiSeleccionado(opciones, chkModoOscuro, "Modo oscuro");
            agregarSiSeleccionado(opciones, chkNotificaciones, "Notificaciones");
            agregarSiSeleccionado(opciones, chkAutoguardado, "Autoguardado");

            actualizarOpciones(opciones.length() == 0 ? "Ninguna" : opciones.toString());
            dispose();
        }

        private void agregarSiSeleccionado(StringBuilder opciones, JCheckBox checkBox, String texto) {
            if (!checkBox.isSelected()) {
                return;
            }
            if (opciones.length() > 0) {
                opciones.append(", ");
            }
            opciones.append(texto);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PanelPreferencias().setVisible(true));
    }
}
