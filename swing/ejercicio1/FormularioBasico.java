import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class FormularioBasico extends JFrame implements ActionListener {
    private final JTextField txtNombre;
    private final JLabel lblResultado;

    public FormularioBasico() {
        setTitle("Formulario basico");
        setSize(380, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new FlowLayout());
        JLabel lblNombre = new JLabel("Introduce tu nombre:");
        txtNombre = new JTextField(20);
        JButton btnSaludar = new JButton("Saludar");
        lblResultado = new JLabel(" ");

        btnSaludar.addActionListener(this);

        panel.add(lblNombre);
        panel.add(txtNombre);
        panel.add(btnSaludar);
        panel.add(lblResultado);
        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String nombre = txtNombre.getText().trim();
        lblResultado.setText(nombre.isEmpty() ? "Introduce un nombre." : "Hola, " + nombre);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormularioBasico().setVisible(true));
    }
}
