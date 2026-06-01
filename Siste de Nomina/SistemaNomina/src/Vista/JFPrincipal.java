package Vista;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class JFPrincipal extends JFrame {

    public JButton btnRegistrarEmpleado;
    public JButton btnCalcularNomina;
    public JButton btnMostrarEmpleados;
    public JButton btnSalir;

    public JTextArea areaResultados;

    public JFPrincipal() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Sistema de Nomina Universitaria");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        Font btnFont = new Font("SansSerif", Font.BOLD, 13);
        Dimension btnSize = new Dimension(200, 42);

        // ── Botones ─────────────────────────────────────────────────────────
        btnRegistrarEmpleado = btn("Registrar Empleado", btnFont, btnSize, new Color(52, 120, 200));
        btnMostrarEmpleados  = btn("Mostrar Empleados",  btnFont, btnSize, new Color(70, 160, 100));
        btnCalcularNomina    = btn("Calcular Nomina",    btnFont, btnSize, new Color(200, 140, 40));
        btnSalir             = btn("Salir",              btnFont, btnSize, new Color(190, 60, 60));

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.Y_AXIS));
        panelBotones.setBorder(BorderFactory.createCompoundBorder(
            new TitledBorder("Acciones"),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        panelBotones.setBackground(new Color(240, 244, 250));

        panelBotones.add(btnRegistrarEmpleado);
        panelBotones.add(Box.createVerticalStrut(10));
        panelBotones.add(btnMostrarEmpleados);
        panelBotones.add(Box.createVerticalStrut(10));
        panelBotones.add(btnCalcularNomina);
        panelBotones.add(Box.createVerticalStrut(10));
        panelBotones.add(btnSalir);

        JPanel wrapBotones = new JPanel(new BorderLayout());
        wrapBotones.setBackground(new Color(240, 244, 250));
        wrapBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 6));
        wrapBotones.add(panelBotones, BorderLayout.NORTH);

        // ── Area resultados ──────────────────────────────────────────────────
        areaResultados = new JTextArea(24, 52);
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaResultados.setLineWrap(true);
        areaResultados.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(areaResultados);
        TitledBorder tb = new TitledBorder("Resultados");
        tb.setTitleFont(new Font("SansSerif", Font.BOLD, 12));
        scroll.setBorder(tb);

        JPanel wrapResultados = new JPanel(new BorderLayout());
        wrapResultados.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));
        wrapResultados.add(scroll, BorderLayout.CENTER);

        // ── Layout principal ─────────────────────────────────────────────────
        JPanel main = new JPanel(new BorderLayout(0, 0));
        main.setBackground(new Color(240, 244, 250));
        main.add(wrapBotones,    BorderLayout.WEST);
        main.add(wrapResultados, BorderLayout.CENTER);

        setContentPane(main);
        pack();
        setLocationRelativeTo(null);
    }

    private JButton btn(String text, Font f, Dimension size, Color bg) {
        JButton b = new JButton(text);
        b.setFont(f);
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(size);
        b.setMaximumSize(size);
        b.setMinimumSize(size);
        b.setOpaque(true);
        b.setBorderPainted(false);
        return b;
    }
}