package Vista;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class JFRegistrarEmpleado extends JFrame {

    // ── Datos comunes ─────────────────────────────────────────────────────
    public JTextField txtNip;
    public JTextField txtCodigo;
    public JTextField txtNombre;
    public JTextField txtDireccion;
    public JTextField txtEmail;
    public JTextField txtDia;
    public JTextField txtMes;
    public JTextField txtAnio;
    public JTextField txtSalarioBase;
    public JComboBox<String> cmbTipoEmpleado;

    // ── Datos específicos compartidos ─────────────────────────────────────
    public JTextField txtEspecialidad;   // Asociado / Catedrático (card activo)

    // ── Administrativo ────────────────────────────────────────────────────
    public JTextField txtCargoCodDep;
    public JTextField txtNombreDep;
    public JTextField txtCargo;

    // ── Catedrático ───────────────────────────────────────────────────────
    public JTextField txtHoras;
    public JTextField txtValorHora;

    // ── Ocasional ─────────────────────────────────────────────────────────
    public JTextField txtTiempoContrato;
    public JTextField txtSalarioMes;
    public JCheckBox  chkModalidad;

    // ── CardLayout ────────────────────────────────────────────────────────
    public CardLayout cardLayout;
    public JPanel     panelEspecifico;

    // ── Botones y área ────────────────────────────────────────────────────
    public JButton  btnGuardar;
    public JButton  btnLimpiar;
    public JButton  btnCerrar;
    public JTextArea areaInfo;

    public JFRegistrarEmpleado() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Registrar Empleado");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        Font labelFont = new Font("SansSerif", Font.PLAIN, 12);
        Font fieldFont = new Font("SansSerif", Font.PLAIN, 12);
        Font btnFont   = new Font("SansSerif", Font.PLAIN, 12);
        Dimension fSize  = new Dimension(170, 24);
        Dimension fSmall = new Dimension(60, 24);

        // ── Panel datos comunes ───────────────────────────────────────────
        JPanel panelComun = new JPanel(new GridBagLayout());
        panelComun.setBorder(new TitledBorder("Datos Generales"));

        GridBagConstraints g = gbc();
        int row = 0;

        g.gridx = 0; g.gridy = row; panelComun.add(lbl("NIP:",       labelFont), g);
        g.gridx = 1; g.weightx = 1; txtNip = field(fieldFont, fSize);
        panelComun.add(txtNip, g);

        row++; g.gridx = 0; g.gridy = row; g.weightx = 0;
        panelComun.add(lbl("Codigo:", labelFont), g);
        g.gridx = 1; g.weightx = 1; txtCodigo = field(fieldFont, fSize);
        panelComun.add(txtCodigo, g);

        row++; g.gridx = 0; g.gridy = row; g.weightx = 0;
        panelComun.add(lbl("Nombre:", labelFont), g);
        g.gridx = 1; g.weightx = 1; txtNombre = field(fieldFont, fSize);
        panelComun.add(txtNombre, g);

        row++; g.gridx = 0; g.gridy = row; g.weightx = 0;
        panelComun.add(lbl("Direccion:", labelFont), g);
        g.gridx = 1; g.weightx = 1; txtDireccion = field(fieldFont, fSize);
        panelComun.add(txtDireccion, g);

        row++; g.gridx = 0; g.gridy = row; g.weightx = 0;
        panelComun.add(lbl("Email:", labelFont), g);
        g.gridx = 1; g.weightx = 1; txtEmail = field(fieldFont, fSize);
        panelComun.add(txtEmail, g);

        // Fecha en una sola fila con 3 campos pequeños
        row++; g.gridx = 0; g.gridy = row; g.weightx = 0;
        panelComun.add(lbl("Vinculacion:", labelFont), g);
        g.gridx = 1; g.weightx = 1;
        JPanel panelFecha = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        txtDia  = field(fieldFont, fSmall); txtDia.setToolTipText("Dia");
        txtMes  = field(fieldFont, fSmall); txtMes.setToolTipText("Mes");
        txtAnio = field(fieldFont, new Dimension(70, 24)); txtAnio.setToolTipText("Anio");
        panelFecha.add(txtDia); panelFecha.add(new JLabel("/")); 
        panelFecha.add(txtMes); panelFecha.add(new JLabel("/"));
        panelFecha.add(txtAnio);
        panelComun.add(panelFecha, g);

        // Tipo y salario base
        row++; g.gridx = 0; g.gridy = row; g.weightx = 0;
        panelComun.add(lbl("Tipo:", labelFont), g);
        g.gridx = 1; g.weightx = 1;
        cmbTipoEmpleado = new JComboBox<>(new String[]{"Administrativo", "Asociado", "Catedrático", "Ocasional"});
        cmbTipoEmpleado.setFont(fieldFont);
        cmbTipoEmpleado.setPreferredSize(fSize);
        panelComun.add(cmbTipoEmpleado, g);

        row++; g.gridx = 0; g.gridy = row; g.weightx = 0;
        panelComun.add(lbl("Salario Base:", labelFont), g);
        g.gridx = 1; g.weightx = 1; txtSalarioBase = field(fieldFont, fSize);
        panelComun.add(txtSalarioBase, g);

        // ── Panels específicos (CardLayout) ───────────────────────────────
        cardLayout      = new CardLayout();
        panelEspecifico = new JPanel(cardLayout);
        panelEspecifico.setBorder(new TitledBorder("Datos Especificos"));

        // Card Administrativo
        JPanel cardAdmin = new JPanel(new GridBagLayout());
        GridBagConstraints ga = gbc();
        ga.gridx = 0; ga.gridy = 0; cardAdmin.add(lbl("Cod. Dependencia:", labelFont), ga);
        ga.gridx = 1; ga.weightx = 1; txtCargoCodDep = field(fieldFont, fSize); cardAdmin.add(txtCargoCodDep, ga);
        ga.gridx = 0; ga.gridy = 1; ga.weightx = 0; cardAdmin.add(lbl("Nombre Dependencia:", labelFont), ga);
        ga.gridx = 1; ga.weightx = 1; txtNombreDep = field(fieldFont, fSize); cardAdmin.add(txtNombreDep, ga);
        ga.gridx = 0; ga.gridy = 2; ga.weightx = 0; cardAdmin.add(lbl("Cargo:", labelFont), ga);
        ga.gridx = 1; ga.weightx = 1; txtCargo = field(fieldFont, fSize); cardAdmin.add(txtCargo, ga);

        // Card Asociado
        JPanel cardAsoc = new JPanel(new GridBagLayout());
        GridBagConstraints gs = gbc();
        gs.gridx = 0; gs.gridy = 0; cardAsoc.add(lbl("Especialidad:", labelFont), gs);
        gs.gridx = 1; gs.weightx = 1;
        txtEspecialidad = field(fieldFont, fSize);
        txtEspecialidad.setName("txtEspAsoc");
        cardAsoc.add(txtEspecialidad, gs);

        // Card Catedrático
        JPanel cardCat = new JPanel(new GridBagLayout());
        GridBagConstraints gc = gbc();
        gc.gridx = 0; gc.gridy = 0; cardCat.add(lbl("Especialidad:", labelFont), gc);
        gc.gridx = 1; gc.weightx = 1; 
        JTextField txtEspCat = field(fieldFont, fSize); 
        txtEspCat.setName("txtEspCat");
        // reusar txtEspecialidad si es Catedrático; controlador usa txtEspecialidad directamente
        cardCat.add(txtEspecialidad, gc);  // se comparte el mismo campo
        gc.gridx = 0; gc.gridy = 1; gc.weightx = 0; cardCat.add(lbl("Horas:", labelFont), gc);
        gc.gridx = 1; gc.weightx = 1; txtHoras = field(fieldFont, fSize); cardCat.add(txtHoras, gc);
        gc.gridx = 0; gc.gridy = 2; gc.weightx = 0; cardCat.add(lbl("Valor por Hora:", labelFont), gc);
        gc.gridx = 1; gc.weightx = 1; txtValorHora = field(fieldFont, fSize); cardCat.add(txtValorHora, gc);

        // Card Ocasional
        JPanel cardOcas = new JPanel(new GridBagLayout());
        GridBagConstraints go = gbc();
        go.gridx = 0; go.gridy = 0; cardOcas.add(lbl("Especialidad:", labelFont), go);
        go.gridx = 1; go.weightx = 1;
        JTextField txtEspOcas = field(fieldFont, fSize);
        txtEspOcas.setName("txtEspOcas");
        cardOcas.add(txtEspOcas, go);
        go.gridx = 0; go.gridy = 1; go.weightx = 0; cardOcas.add(lbl("Tiempo Contrato (meses):", labelFont), go);
        go.gridx = 1; go.weightx = 1; txtTiempoContrato = field(fieldFont, fSize); cardOcas.add(txtTiempoContrato, go);
        go.gridx = 0; go.gridy = 2; go.weightx = 0; cardOcas.add(lbl("Salario Mensual:", labelFont), go);
        go.gridx = 1; go.weightx = 1; txtSalarioMes = field(fieldFont, fSize); cardOcas.add(txtSalarioMes, go);
        go.gridx = 0; go.gridy = 3; go.gridwidth = 2;
        chkModalidad = new JCheckBox("Tiempo completo");
        chkModalidad.setFont(labelFont);
        cardOcas.add(chkModalidad, go);

        panelEspecifico.add(cardAdmin, "Administrativo");
        panelEspecifico.add(cardAsoc,  "Asociado");
        panelEspecifico.add(cardCat,   "Catedrático");
        panelEspecifico.add(cardOcas,  "Ocasional");

        // ── Panel botones ─────────────────────────────────────────────────
        btnGuardar = btn("Guardar", btnFont);
        btnLimpiar = btn("Limpiar", btnFont);
        btnCerrar  = btn("Cerrar",  btnFont);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 6));
        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCerrar);

        // ── Área info ─────────────────────────────────────────────────────
        areaInfo = new JTextArea(3, 46);
        areaInfo.setEditable(false);
        areaInfo.setFont(new Font("Monospaced", Font.PLAIN, 11));
        areaInfo.setLineWrap(true);
        areaInfo.setWrapStyleWord(true);
        JScrollPane scrollInfo = new JScrollPane(areaInfo);
        scrollInfo.setBorder(new TitledBorder("Informacion"));

        JPanel panelInf = new JPanel(new BorderLayout());
        panelInf.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
        panelInf.add(scrollInfo, BorderLayout.CENTER);

        // ── Layout principal ──────────────────────────────────────────────
        JPanel panelSuperior = new JPanel(new GridBagLayout());
        GridBagConstraints gbcS = new GridBagConstraints();
        gbcS.insets  = new Insets(8, 8, 4, 8);
        gbcS.fill    = GridBagConstraints.BOTH;
        gbcS.weighty = 1;

        gbcS.gridx = 0; gbcS.weightx = 0.5;
        panelSuperior.add(panelComun, gbcS);
        gbcS.gridx = 1; gbcS.weightx = 0.5;
        panelSuperior.add(panelEspecifico, gbcS);

        JPanel main = new JPanel(new BorderLayout(0, 4));
        main.add(panelSuperior, BorderLayout.CENTER);
        main.add(panelBotones,  BorderLayout.SOUTH);
        // mover área info antes del pack
        JPanel panelSur = new JPanel(new BorderLayout());
        panelSur.add(panelBotones, BorderLayout.NORTH);
        panelSur.add(panelInf,     BorderLayout.CENTER);
        main.add(panelSur, BorderLayout.SOUTH);

        setContentPane(main);
        pack();
        setLocationRelativeTo(null);
    }

    // ── Helpers ──────────────────────────────────────────────────────────

    private JLabel lbl(String text, Font f) {
        JLabel l = new JLabel(text);
        l.setFont(f);
        return l;
    }

    private JTextField field(Font f, Dimension d) {
        JTextField tf = new JTextField();
        tf.setFont(f);
        tf.setPreferredSize(d);
        return tf;
    }

    private JButton btn(String text, Font f) {
        JButton b = new JButton(text);
        b.setFont(f);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private GridBagConstraints gbc() {
        GridBagConstraints g = new GridBagConstraints();
        g.insets  = new Insets(4, 8, 4, 8);
        g.fill    = GridBagConstraints.HORIZONTAL;
        g.anchor  = GridBagConstraints.WEST;
        g.weightx = 0;
        return g;
    }
}
