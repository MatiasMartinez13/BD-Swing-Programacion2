import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class PantallaLogin extends JFrame implements ActionListener {
    private final JTextField txtUsuario;
    private final JPasswordField txtContrasena;
    private final char[] contrasenaSecreta = "java123".toCharArray();

    public PantallaLogin() {
        setTitle("Login");
        setSize(330, 170);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 8, 8));
        txtUsuario = new JTextField(20);
        txtContrasena = new JPasswordField(20);
        txtContrasena.setEchoChar('*');
        JButton btnAcceder = new JButton("Acceder");
        btnAcceder.addActionListener(this);

        panel.add(new JLabel("Usuario:"));
        panel.add(txtUsuario);
        panel.add(new JLabel("Contrasena:"));
        panel.add(txtContrasena);
        panel.add(new JLabel());
        panel.add(btnAcceder);
        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        char[] ingresada = txtContrasena.getPassword();
        boolean correcta = Arrays.equals(contrasenaSecreta, ingresada);
        Arrays.fill(ingresada, '\0');

        if (correcta) {
            JOptionPane.showMessageDialog(this, "Acceso correcto. Bienvenido " + txtUsuario.getText().trim());
        } else {
            JOptionPane.showMessageDialog(this, "Contrasena incorrecta.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PantallaLogin().setVisible(true));
    }
}
