import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class FrmJuego extends JFrame {

    private JPanel pnlJugador1, pnlJugador2;
    private JTabbedPane tpJugadores;
    private Jugador jugador1 = new Jugador();
    private Jugador jugador2 = new Jugador();

    public FrmJuego() {
        setSize(800, 450);
        setTitle("Juego de Cartas - Punto 4");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JButton btnRepartir = new JButton("Repartir");
        btnRepartir.setBounds(10, 10, 100, 25);
        add(btnRepartir);

        JButton btnVerificar = new JButton("Verificar");
        btnVerificar.setBounds(120, 10, 100, 25);
        add(btnVerificar);

        tpJugadores = new JTabbedPane();
        tpJugadores.setBounds(10, 50, 760, 300);
        add(tpJugadores);

        pnlJugador1 = new JPanel();
        pnlJugador1.setBackground(new Color(34, 139, 34));
        pnlJugador2 = new JPanel();
        pnlJugador2.setBackground(new Color(0, 128, 128));

        tpJugadores.add(pnlJugador1, "Santiago");
        tpJugadores.add(pnlJugador2, "Jeronimo");
        
        btnRepartir.addActionListener(e -> {
            jugador1.repartir();
            jugador2.repartir();
            jugador1.mostrar(pnlJugador1);
            jugador2.mostrar(pnlJugador2);
        });

        btnVerificar.addActionListener(e -> {
            verificarGrupos();
        });
    }

    private void verificarGrupos() {
    try {
        String resultado = "";
        if (tpJugadores.getSelectedIndex() == 0) {
            resultado = jugador1.obtenerResultadosCompletos();
        } else {
            resultado = jugador2.obtenerResultadosCompletos();
        }

        JOptionPane.showMessageDialog(this, resultado, "Análisis de la Mano", JOptionPane.INFORMATION_MESSAGE);
        
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error al verificar: " + ex.getMessage());
    }
    }

    public static void main(String[] args) {
        new FrmJuego().setVisible(true);
    }
}