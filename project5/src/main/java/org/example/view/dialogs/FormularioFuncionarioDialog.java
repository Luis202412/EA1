package org.example.view.dialogs;

import org.example.controller.FuncionarioController;
import org.example.exception.DAOException;
import org.example.exception.DatosInvalidosException;
import org.example.exception.FuncionarioNotFoundException;
import org.example.exception.FuncionarioYaExisteException;
import org.example.model.Funcionario;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Diálogo flotante para crear y editar funcionarios
 */
public class FormularioFuncionarioDialog extends JDialog {
    
    private FuncionarioController controller;
    private Funcionario funcionarioOriginal;
    private boolean esEdicion;
    private boolean guardadoExitoso = false;
    
    private JTextField txtTipoId, txtNumeroId, txtNombres, txtApellidos;
    private JTextField txtDireccion, txtTelefono, txtFechaNacimiento;
    private JComboBox<String> cmbEstadoCivil, cmbSexo;
    private JButton btnGuardar, btnCancelar;
    
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    public FormularioFuncionarioDialog(Window parent, FuncionarioController controller) {
        super(parent, "Nuevo Funcionario", ModalityType.APPLICATION_MODAL);
        this.controller = controller;
        this.esEdicion = false;
        initializeDialog();
    }
    
    public FormularioFuncionarioDialog(Window parent, FuncionarioController controller, Funcionario funcionario) {
        super(parent, "Editar Funcionario", ModalityType.APPLICATION_MODAL);
        this.controller = controller;
        this.funcionarioOriginal = funcionario;
        this.esEdicion = true;
        initializeDialog();
        cargarDatosFuncionario(funcionario);
    }
    
    private void initializeDialog() {
        setupComponents();
        setupLayout();
        setupEventListeners();
        
        setSize(650, 600);
        setLocationRelativeTo(getParent());
        setResizable(true);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    }
    
    private void setupComponents() {
        txtTipoId = crearCampoTexto(10, "CC, CE, TI, PA");
        txtNumeroId = crearCampoTexto(15, "Número de identificación");
        txtNombres = crearCampoTexto(20, "Nombres completos");
        txtApellidos = crearCampoTexto(20, "Apellidos completos");
        txtDireccion = crearCampoTexto(30, "Dirección de residencia");
        txtTelefono = crearCampoTexto(15, "Número de teléfono");
        txtFechaNacimiento = crearCampoTexto(10, "dd/MM/yyyy");
        
        cmbEstadoCivil = new JComboBox<>(new String[]{"Seleccione...", "Soltero", "Casado", "Divorciado", "Viudo", "Unión Libre"});
        cmbSexo = new JComboBox<>(new String[]{"Seleccione...", "M", "F"});
        
        estilizarComboBox(cmbEstadoCivil);
        estilizarComboBox(cmbSexo);
        
        if (esEdicion) {
            txtNumeroId.setEnabled(false);
            txtNumeroId.setBackground(new Color(248, 249, 250));
        }
        
        btnGuardar = crearBotonModerno("💾 Guardar", new Color(40, 167, 69), Color.WHITE);
        btnCancelar = crearBotonModerno("❌ Cancelar", new Color(108, 117, 125), Color.WHITE);
    }
    
    private JTextField crearCampoTexto(int columnas, String placeholder) {
        JTextField campo = new JTextField(columnas);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(206, 212, 218), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        campo.setForeground(Color.GRAY);
        campo.setText(placeholder);
        
        campo.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (campo.getText().equals(placeholder)) {
                    campo.setText("");
                    campo.setForeground(Color.BLACK);
                }
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (campo.getText().trim().isEmpty()) {
                    campo.setForeground(Color.GRAY);
                    campo.setText(placeholder);
                }
            }
        });
        
        return campo;
    }
    
    private void estilizarComboBox(JComboBox<String> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        combo.setBackground(Color.WHITE);
        combo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(206, 212, 218), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
    }
    
    private JButton crearBotonModerno(String texto, Color colorFondo, Color colorTexto) {
        JButton boton = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color colorActual = colorFondo;
                if (getModel().isRollover()) {
                    colorActual = colorFondo.brighter();
                }
                if (getModel().isPressed()) {
                    colorActual = colorFondo.darker();
                }
                
                g2d.setColor(colorActual);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                
                g2d.setColor(colorActual.darker());
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 12, 12);
                
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setForeground(colorTexto);
        boton.setPreferredSize(new Dimension(130, 45));
        boton.setContentAreaFilled(false);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return boton;
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout(15, 15));
        
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 20));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        panelPrincipal.setBackground(Color.WHITE);
        
        JLabel titulo = new JLabel(esEdicion ? "✏️ Editar Funcionario" : "➕ Nuevo Funcionario");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(new Color(33, 37, 41));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelPrincipal.add(titulo, BorderLayout.NORTH);
        
        JPanel panelFormulario = crearPanelFormulario();
        JScrollPane scrollPane = new JScrollPane(panelFormulario);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBackground(Color.WHITE);
        scrollPane.getViewport().setBackground(Color.WHITE);
        panelPrincipal.add(scrollPane, BorderLayout.CENTER);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panelBotones.setBackground(Color.WHITE);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        
        add(panelPrincipal, BorderLayout.CENTER);
    }
    
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(crearTituloSeccion("🆔 Información de Identificación"), gbc);
        
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(crearLabel("Tipo de ID:"), gbc);
        gbc.gridx = 1;
        panel.add(txtTipoId, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(crearLabel("Número de ID:"), gbc);
        gbc.gridx = 1;
        panel.add(txtNumeroId, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 8, 8, 8);
        panel.add(crearTituloSeccion("👤 Información Personal"), gbc);
        
        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(crearLabel("Nombres:"), gbc);
        gbc.gridx = 1;
        panel.add(txtNombres, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(crearLabel("Apellidos:"), gbc);
        gbc.gridx = 1;
        panel.add(txtApellidos, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(crearLabel("Estado Civil:"), gbc);
        gbc.gridx = 1;
        panel.add(cmbEstadoCivil, gbc);
        
        gbc.gridx = 0; gbc.gridy = 7;
        panel.add(crearLabel("Sexo:"), gbc);
        gbc.gridx = 1;
        panel.add(cmbSexo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 8;
        panel.add(crearLabel("Fecha de Nacimiento:"), gbc);
        gbc.gridx = 1;
        panel.add(txtFechaNacimiento, gbc);
        
        gbc.gridx = 0; gbc.gridy = 9; gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 8, 8, 8);
        panel.add(crearTituloSeccion("📞 Información de Contacto"), gbc);
        
        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.gridx = 0; gbc.gridy = 10;
        panel.add(crearLabel("Dirección:"), gbc);
        gbc.gridx = 1;
        panel.add(txtDireccion, gbc);
        
        gbc.gridx = 0; gbc.gridy = 11;
        panel.add(crearLabel("Teléfono:"), gbc);
        gbc.gridx = 1;
        panel.add(txtTelefono, gbc);
        
        return panel;
    }
    
    private JLabel crearTituloSeccion(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(new Color(52, 144, 220));
        return label;
    }
    
    private JLabel crearLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        label.setForeground(new Color(73, 80, 87));
        return label;
    }
    
    private void setupEventListeners() {
        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarFuncionario();
            }
        });
        
        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
    
    private void guardarFuncionario() {
        try {
            Funcionario funcionario = obtenerDatosFormulario();
            
            if (esEdicion) {
                controller.actualizarFuncionario(funcionario);
                mostrarMensaje("El funcionario " + funcionario.getNombreCompleto() + " ha sido actualizado exitosamente.", 
                              "Funcionario Actualizado", JOptionPane.INFORMATION_MESSAGE);
            } else {
                controller.crearFuncionario(funcionario);
                mostrarMensaje("El funcionario " + funcionario.getNombreCompleto() + " ha sido creado exitosamente.", 
                              "Funcionario Creado", JOptionPane.INFORMATION_MESSAGE);
            }
            
            guardadoExitoso = true;
            dispose();
            
        } catch (DatosInvalidosException e) {
            mostrarMensaje("Por favor revise los datos ingresados:\n" + e.getMessage().replace("Datos inválidos: ", ""), 
                          "Datos Incorrectos", JOptionPane.WARNING_MESSAGE);
        } catch (FuncionarioYaExisteException e) {
            mostrarMensaje("Ya existe un funcionario con este número de identificación.\nPor favor verifique el número ingresado.", 
                          "Funcionario Duplicado", JOptionPane.WARNING_MESSAGE);
        } catch (FuncionarioNotFoundException e) {
            mostrarMensaje("No se encontró el funcionario que intenta actualizar.\nPuede que haya sido eliminado por otro usuario.", 
                          "Funcionario No Encontrado", JOptionPane.WARNING_MESSAGE);
        } catch (DAOException e) {
            mostrarMensaje("Ocurrió un error al guardar el funcionario:\n" + e.getMessage(), 
                          "Error del Sistema", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            mostrarMensaje("Error inesperado:\n" + e.getMessage(), 
                          "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private Funcionario obtenerDatosFormulario() throws DatosInvalidosException {
        String tipoId = obtenerTextoLimpio(txtTipoId, "CC, CE, TI, PA");
        String numeroId = obtenerTextoLimpio(txtNumeroId, "Número de identificación");
        String nombres = obtenerTextoLimpio(txtNombres, "Nombres completos");
        String apellidos = obtenerTextoLimpio(txtApellidos, "Apellidos completos");
        String direccion = obtenerTextoLimpio(txtDireccion, "Dirección de residencia");
        String telefono = obtenerTextoLimpio(txtTelefono, "Número de teléfono");
        String fechaTexto = obtenerTextoLimpio(txtFechaNacimiento, "dd/MM/yyyy");
        
        String estadoCivil = (String) cmbEstadoCivil.getSelectedItem();
        String sexo = (String) cmbSexo.getSelectedItem();
        
        if (estadoCivil == null || estadoCivil.equals("Seleccione...")) {
            throw new DatosInvalidosException("Debe seleccionar un estado civil");
        }
        
        if (sexo == null || sexo.equals("Seleccione...")) {
            throw new DatosInvalidosException("Debe seleccionar el sexo");
        }
        
        if (fechaTexto.isEmpty()) {
            throw new DatosInvalidosException("La fecha de nacimiento es obligatoria");
        }
        
        LocalDate fechaNacimiento;
        try {
            fechaNacimiento = LocalDate.parse(fechaTexto, FORMATO_FECHA);
        } catch (DateTimeParseException e) {
            throw new DatosInvalidosException("Formato de fecha inválido. Use dd/MM/yyyy");
        }
        
        return new Funcionario(tipoId, numeroId, nombres, apellidos, estadoCivil, sexo, direccion, telefono, fechaNacimiento);
    }
    
    private String obtenerTextoLimpio(JTextField campo, String placeholder) {
        String texto = campo.getText().trim();
        if (texto.equals(placeholder)) {
            return "";
        }
        return texto;
    }
    
    private void cargarDatosFuncionario(Funcionario funcionario) {
        establecerTextoEnCampo(txtTipoId, funcionario.getTipoIdentificacion(), "CC, CE, TI, PA");
        establecerTextoEnCampo(txtNumeroId, funcionario.getNumeroIdentificacion(), "Número de identificación");
        establecerTextoEnCampo(txtNombres, funcionario.getNombres(), "Nombres completos");
        establecerTextoEnCampo(txtApellidos, funcionario.getApellidos(), "Apellidos completos");
        establecerTextoEnCampo(txtDireccion, funcionario.getDireccion(), "Dirección de residencia");
        establecerTextoEnCampo(txtTelefono, funcionario.getTelefono(), "Número de teléfono");
        
        cmbEstadoCivil.setSelectedItem(funcionario.getEstadoCivil());
        cmbSexo.setSelectedItem(funcionario.getSexo());
        
        if (funcionario.getFechaNacimiento() != null) {
            establecerTextoEnCampo(txtFechaNacimiento, funcionario.getFechaNacimiento().format(FORMATO_FECHA), "dd/MM/yyyy");
        }
    }
    
    private void establecerTextoEnCampo(JTextField campo, String valor, String placeholder) {
        if (valor != null && !valor.isEmpty()) {
            campo.setText(valor);
            campo.setForeground(Color.BLACK);
        } else {
            campo.setText(placeholder);
            campo.setForeground(Color.GRAY);
        }
    }
    
    private void mostrarMensaje(String mensaje, String titulo, int tipo) {
        String icono = "";
        switch (tipo) {
            case JOptionPane.INFORMATION_MESSAGE:
                icono = "✅ ";
                break;
            case JOptionPane.WARNING_MESSAGE:
                icono = "⚠️ ";
                break;
            case JOptionPane.ERROR_MESSAGE:
                icono = "❌ ";
                break;
        }
        
        JOptionPane.showMessageDialog(this, icono + mensaje, titulo, tipo);
    }
    
    public boolean isGuardadoExitoso() {
        return guardadoExitoso;
    }
}