import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class EmpleadosVista extends JFrame {
    private final EmpleadoDAO dao = new EmpleadoDAO();
    private final DefaultTableModel modeloTabla;
    private final JTable tabla;
    private final JTextField txtId;
    private final JTextField txtNombre;
    private final JTextField txtDepartamento;

    public EmpleadosVista() {
        setTitle("Empleados");
        setSize(720, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtId = new JTextField();
        txtId.setEditable(false);
        txtNombre = new JTextField();
        txtDepartamento = new JTextField();

        JButton btnModificar = new JButton("Modificar");
        JButton btnEliminar = new JButton("Eliminar");

        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 8, 8));
        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);
        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("Departamento:"));
        panelFormulario.add(txtDepartamento);
        panelFormulario.add(btnModificar);
        panelFormulario.add(btnEliminar);

        modeloTabla = new DefaultTableModel(new Object[] { "ID", "Nombre", "Departamento" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);
        cargarTabla();

        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    txtId.setText(modeloTabla.getValueAt(fila, 0).toString());
                    txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
                    txtDepartamento.setText(modeloTabla.getValueAt(fila, 2).toString());
                }
            }
        });

        btnModificar.addActionListener(e -> modificarEmpleado());
        btnEliminar.addActionListener(e -> eliminarEmpleado());

        add(panelFormulario, BorderLayout.WEST);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Empleado empleado : dao.consultarTodos()) {
            modeloTabla.addRow(new Object[] {
                    empleado.getId(),
                    empleado.getNombre(),
                    empleado.getDepartamento()
            });
        }
    }

    private void modificarEmpleado() {
        if (txtId.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Selecciona un empleado.");
            return;
        }

        Empleado empleado = new Empleado(
                Integer.parseInt(txtId.getText()),
                txtNombre.getText().trim(),
                txtDepartamento.getText().trim());

        if (dao.modificar(empleado)) {
            cargarTabla();
            limpiarCampos();
        }
    }

    private void eliminarEmpleado() {
        if (txtId.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Selecciona un empleado.");
            return;
        }

        if (dao.eliminar(Integer.parseInt(txtId.getText()))) {
            cargarTabla();
            limpiarCampos();
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtDepartamento.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmpleadosVista().setVisible(true));
    }
}
