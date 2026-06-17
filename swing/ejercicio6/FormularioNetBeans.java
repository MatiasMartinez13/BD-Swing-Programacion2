import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class FormularioNetBeans extends JFrame {
    private JTextField txtNombre;
    private JTextField txtCorreo;

    public FormularioNetBeans() {
        initComponents();
    }

    private void initComponents() {
        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblCorreo = new JLabel("Correo:");
        txtNombre = new JTextField();
        txtCorreo = new JTextField();
        JButton btnGuardar = new JButton("Guardar");

        btnGuardar.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Nombre: " + txtNombre.getText() + "\nCorreo: " + txtCorreo.getText()));

        setTitle("Formulario NetBeans");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(lblNombre)
                                .addComponent(lblCorreo))
                        .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                .addComponent(txtNombre, 220, 220, Short.MAX_VALUE)
                                .addComponent(txtCorreo, 220, 220, Short.MAX_VALUE)))
                .addComponent(btnGuardar, GroupLayout.Alignment.TRAILING));

        layout.setVerticalGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblNombre)
                        .addComponent(txtNombre))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                        .addComponent(lblCorreo)
                        .addComponent(txtCorreo))
                .addComponent(btnGuardar));

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormularioNetBeans().setVisible(true));
    }
}
