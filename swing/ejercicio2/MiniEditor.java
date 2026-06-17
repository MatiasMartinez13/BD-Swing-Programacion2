import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class MiniEditor extends JFrame implements ActionListener {
    private final JTextArea areaTexto;
    private final JMenuItem itemLimpiar;
    private final JMenuItem itemSalir;

    public MiniEditor() {
        setTitle("Mini editor de texto");
        setSize(520, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar barraMenu = new JMenuBar();
        JMenu menuArchivo = new JMenu("Archivo");
        itemLimpiar = new JMenuItem("Limpiar texto");
        itemSalir = new JMenuItem("Salir");

        itemLimpiar.addActionListener(this);
        itemSalir.addActionListener(this);

        menuArchivo.add(itemLimpiar);
        menuArchivo.add(itemSalir);
        barraMenu.add(menuArchivo);
        setJMenuBar(barraMenu);

        areaTexto = new JTextArea();
        add(new JScrollPane(areaTexto), BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object origen = e.getSource();
        if (origen == itemLimpiar) {
            areaTexto.setText("");
        } else if (origen == itemSalir) {
            dispose();
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MiniEditor().setVisible(true));
    }
}
