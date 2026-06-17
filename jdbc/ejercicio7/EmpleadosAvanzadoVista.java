import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

public class EmpleadosAvanzadoVista extends JFrame {
    private static final String URL = "jdbc:mysql://localhost:3306/empresa_db_avanzado";
    private static final String USER = "root";
    private static final String PASSWORD = "tu_contrasena_aqui";

    private final DefaultTableModel modeloTabla;
    private final JTable tabla;
    private final JTextField txtId;
    private final JTextField txtNombre;
    private final JComboBox<Departamento> cmbDepartamento;
    private final JLabel lblFoto;
    private String rutaFoto;

    public EmpleadosAvanzadoVista() {
        setTitle("CRUD avanzado de empleados");
        setSize(900, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtId = new JTextField();
        txtId.setEditable(false);
        txtNombre = new JTextField();
        cmbDepartamento = new JComboBox<>();
        lblFoto = new JLabel("Sin foto", JLabel.CENTER);

        JButton btnNuevo = new JButton("Nuevo");
        JButton btnGuardar = new JButton("Guardar");
        JButton btnModificar = new JButton("Modificar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnBuscarFoto = new JButton("Buscar foto");

        JPanel panelFormulario = new JPanel(new GridLayout(8, 2, 8, 8));
        panelFormulario.add(new JLabel("ID:"));
        panelFormulario.add(txtId);
        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("Departamento:"));
        panelFormulario.add(cmbDepartamento);
        panelFormulario.add(btnBuscarFoto);
        panelFormulario.add(lblFoto);
        panelFormulario.add(btnNuevo);
        panelFormulario.add(btnGuardar);
        panelFormulario.add(btnModificar);
        panelFormulario.add(btnEliminar);

        modeloTabla = new DefaultTableModel(new Object[] { "ID", "Nombre", "Departamento", "Foto" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);

        cargarDepartamentos();
        cargarTabla();

        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                seleccionarEmpleado();
            }
        });

        btnNuevo.addActionListener(e -> limpiarCampos());
        btnGuardar.addActionListener(e -> guardarEmpleado());
        btnModificar.addActionListener(e -> modificarEmpleado());
        btnEliminar.addActionListener(e -> eliminarEmpleado());
        btnBuscarFoto.addActionListener(e -> buscarFoto());

        add(panelFormulario, BorderLayout.WEST);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private void cargarDepartamentos() {
        cmbDepartamento.removeAllItems();
        String sql = "SELECT id_depto, nombre_depto FROM departamentos ORDER BY nombre_depto";

        try (Connection conn = conectar();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                cmbDepartamento.addItem(new Departamento(
                        rs.getInt("id_depto"),
                        rs.getString("nombre_depto")));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar departamentos: " + e.getMessage());
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        String sql = """
                SELECT e.id, e.nombre, d.nombre_depto, e.foto
                FROM empleados e
                INNER JOIN departamentos d ON e.id_depto = d.id_depto
                ORDER BY e.id
                """;

        try (Connection conn = conectar();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                modeloTabla.addRow(new Object[] {
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("nombre_depto"),
                        rs.getString("foto")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar empleados: " + e.getMessage());
        }
    }

    private void guardarEmpleado() {
        Departamento departamento = (Departamento) cmbDepartamento.getSelectedItem();
        if (departamento == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un departamento.");
            return;
        }

        String sql = "INSERT INTO empleados (nombre, id_depto, foto) VALUES (?, ?, ?)";
        try (Connection conn = conectar();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, txtNombre.getText().trim());
            ps.setInt(2, departamento.getId());
            ps.setString(3, rutaFoto);
            ps.executeUpdate();
            cargarTabla();
            limpiarCampos();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage());
        }
    }

    private void modificarEmpleado() {
        if (txtId.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Selecciona un empleado.");
            return;
        }

        Departamento departamento = (Departamento) cmbDepartamento.getSelectedItem();
        String sql = "UPDATE empleados SET nombre = ?, id_depto = ?, foto = ? WHERE id = ?";
        try (Connection conn = conectar();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, txtNombre.getText().trim());
            ps.setInt(2, departamento.getId());
            ps.setString(3, rutaFoto);
            ps.setInt(4, Integer.parseInt(txtId.getText()));
            ps.executeUpdate();
            cargarTabla();
            limpiarCampos();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al modificar: " + e.getMessage());
        }
    }

    private void eliminarEmpleado() {
        if (txtId.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Selecciona un empleado.");
            return;
        }

        String sql = "DELETE FROM empleados WHERE id = ?";
        try (Connection conn = conectar();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, Integer.parseInt(txtId.getText()));
            ps.executeUpdate();
            cargarTabla();
            limpiarCampos();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
        }
    }

    private void seleccionarEmpleado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            return;
        }

        txtId.setText(modeloTabla.getValueAt(fila, 0).toString());
        txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
        seleccionarDepartamento(modeloTabla.getValueAt(fila, 2).toString());
        Object valorFoto = modeloTabla.getValueAt(fila, 3);
        rutaFoto = valorFoto == null ? null : valorFoto.toString();
        mostrarFoto(rutaFoto);
    }

    private void seleccionarDepartamento(String nombreDepartamento) {
        for (int i = 0; i < cmbDepartamento.getItemCount(); i++) {
            Departamento departamento = cmbDepartamento.getItemAt(i);
            if (departamento.getNombre().equals(nombreDepartamento)) {
                cmbDepartamento.setSelectedIndex(i);
                return;
            }
        }
    }

    private void buscarFoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Imagenes", "jpg", "jpeg", "png", "gif"));
        int resultado = chooser.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivo = chooser.getSelectedFile();
            rutaFoto = archivo.getAbsolutePath();
            mostrarFoto(rutaFoto);
        }
    }

    private void mostrarFoto(String ruta) {
        if (ruta == null || ruta.isBlank() || !new File(ruta).exists()) {
            lblFoto.setIcon(null);
            lblFoto.setText("Sin foto");
            return;
        }

        ImageIcon icono = new ImageIcon(ruta);
        Image imagen = icono.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        lblFoto.setText("");
        lblFoto.setIcon(new ImageIcon(imagen));
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        if (cmbDepartamento.getItemCount() > 0) {
            cmbDepartamento.setSelectedIndex(0);
        }
        rutaFoto = null;
        mostrarFoto(null);
    }

    private static class Departamento {
        private final int id;
        private final String nombre;

        Departamento(int id, String nombre) {
            this.id = id;
            this.nombre = nombre;
        }

        int getId() {
            return id;
        }

        String getNombre() {
            return nombre;
        }

        @Override
        public String toString() {
            return nombre;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmpleadosAvanzadoVista().setVisible(true));
    }
}
