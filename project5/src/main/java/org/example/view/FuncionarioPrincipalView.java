package org.example.view;

import org.example.controller.FuncionarioController;
import org.example.exception.DAOException;
import org.example.exception.FuncionarioNotFoundException;
import org.example.model.Funcionario;
import org.example.view.dialogs.FormularioFuncionarioDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Ventana principal de la aplicación de gestión de funcionarios
 */
public class FuncionarioPrincipalView extends JFrame {
    
    private FuncionarioController controller;
    
    // Componentes de la interfaz
    private JTable tablaFuncionarios;
    private DefaultTableModel modeloTabla;
    private JButton btnNuevo, btnEditar, btnEliminar, btnBuscar, btnRefrescar;
    private JLabel lblEstadisticas;
    
    public FuncionarioPrincipalView() {
        controller = new FuncionarioController();
        
        configurarLookAndFeel();
        
        initializeComponents();
        setupLayout();
        setupEventListeners();
        cargarDatosTabla();
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("🏛️ Gestión de Funcionarios - Universidad Digital de Antioquia");
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1000, 600));
        
        try {
            // setIconImage(Toolkit.getDefaultToolkit().getImage("icon.png"));
        } catch (Exception e) {
        }
    }
    
    private void configurarLookAndFeel() {
        try {
            UIManager.put("Button.arc", 10);
            UIManager.put("Component.arc", 8);
            UIManager.put("ProgressBar.arc", 10);
            UIManager.put("TextComponent.arc", 8);
            
            UIManager.put("Button.background", new Color(70, 130, 180));
            UIManager.put("Button.foreground", Color.WHITE);
            UIManager.put("Button.focusPainted", false);
            
        } catch (Exception e) {
            System.err.println("No se pudo configurar el tema: " + e.getMessage());
        }
    }
    
    private void initializeComponents() {
        Color azulPrincipal = new Color(52, 144, 220);
        Color azulEditar = new Color(255, 193, 7);
        Color azulEliminar = new Color(220, 53, 69);
        Color azulSecundario = new Color(108, 117, 125);
        Color azulBuscar = new Color(23, 162, 184);
        
        btnNuevo = crearBotonRedondeado("➕ Nuevo Funcionario", azulPrincipal, Color.WHITE);
        btnEditar = crearBotonRedondeado("✏️ Editar", azulEditar, Color.BLACK);
        btnEliminar = crearBotonRedondeado("🗑️ Eliminar", azulEliminar, Color.WHITE);
        btnBuscar = crearBotonRedondeado("🔍 Buscar", azulBuscar, Color.WHITE);
        btnRefrescar = crearBotonRedondeado("� Refrescar", azulSecundario, Color.WHITE);
        
        configurarTabla();
    }
    
    private JButton crearBotonRedondeado(String texto, Color colorFondo, Color colorTexto) {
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
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                g2d.setColor(colorActual.darker());
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 15, 15);
                
                g2d.dispose();
                
                super.paintComponent(g);
            }
        };
        
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setForeground(colorTexto);
        boton.setPreferredSize(new Dimension(120, 40));
        boton.setContentAreaFilled(false);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        return boton;
    }
    
    private void configurarTabla() {
        String[] columnas = {"Tipo ID", "Número ID", "Nombres", "Apellidos", "Estado Civil", "Sexo", "Teléfono"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaFuncionarios = new JTable(modeloTabla);
        tablaFuncionarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaFuncionarios.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tablaFuncionarios.setRowHeight(25);
        tablaFuncionarios.setGridColor(new Color(233, 236, 239));
        tablaFuncionarios.setSelectionBackground(new Color(232, 245, 253));
        tablaFuncionarios.setSelectionForeground(Color.BLACK);
        
        tablaFuncionarios.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tablaFuncionarios.getTableHeader().setBackground(new Color(248, 249, 250));
        tablaFuncionarios.getTableHeader().setForeground(new Color(73, 80, 87));
        tablaFuncionarios.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(222, 226, 230)));
        
        tablaFuncionarios.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarFuncionarioSeleccionado();
            }
        });
        
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modeloTabla);
        tablaFuncionarios.setRowSorter(sorter);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout(15, 15));
        
        JPanel panelPrincipal = new JPanel(new BorderLayout(20, 20));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        panelPrincipal.setBackground(new Color(248, 249, 250));
        
        JPanel headerPanel = crearHeaderPanel();
        panelPrincipal.add(headerPanel, BorderLayout.NORTH);
        
        JPanel panelTabla = crearPanelTabla();
        panelPrincipal.add(panelTabla, BorderLayout.CENTER);
        
        JPanel panelBotones = crearPanelBotonesSimple();
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        
        add(panelPrincipal, BorderLayout.CENTER);
    }
    
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(248, 249, 250));
        
        JLabel tituloTabla = new JLabel("📋 Funcionarios Registrados");
        tituloTabla.setFont(new Font("Segoe UI", Font.BOLD, 18));
        tituloTabla.setForeground(new Color(73, 80, 87));
        tituloTabla.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        JScrollPane scrollPane = new JScrollPane(tablaFuncionarios);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(222, 226, 230), 1));
        scrollPane.setBackground(Color.WHITE);
        scrollPane.getViewport().setBackground(Color.WHITE);
        
        panel.add(tituloTabla, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelBotonesSimple() {
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panelBotones.setBackground(new Color(248, 249, 250));
        
        panelBotones.add(btnNuevo);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnRefrescar);
        
        return panelBotones;
    }
    
    private JPanel crearHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(248, 249, 250));
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JLabel titulo = new JLabel("🏛️ Sistema de Gestión de Funcionarios");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(new Color(33, 37, 41));
        
        JLabel subtitulo = new JLabel("Universidad Digital de Antioquia - Área de Recursos Humanos");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(108, 117, 125));
        
        JPanel tituloPanel = new JPanel();
        tituloPanel.setLayout(new BoxLayout(tituloPanel, BoxLayout.Y_AXIS));
        tituloPanel.setBackground(new Color(248, 249, 250));
        tituloPanel.add(titulo);
        tituloPanel.add(Box.createVerticalStrut(5));
        tituloPanel.add(subtitulo);
        
        header.add(tituloPanel, BorderLayout.WEST);
        
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        statsPanel.setBackground(new Color(248, 249, 250));
        
        lblEstadisticas = new JLabel("👥 Total funcionarios: 0");
        lblEstadisticas.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblEstadisticas.setForeground(new Color(108, 117, 125));
        statsPanel.add(lblEstadisticas);
        
        header.add(statsPanel, BorderLayout.EAST);
        
        return header;
    }
    private void setupEventListeners() {
        btnNuevo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirFormularioNuevo();
            }
        });
        
        btnEditar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editarFuncionarioSeleccionado();
            }
        });
        
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarFuncionarioSeleccionado();
            }
        });
        
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarFuncionarioPorId();
            }
        });
        
        btnRefrescar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cargarDatosTabla();
            }
        });
        
        tablaFuncionarios.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    editarFuncionarioSeleccionado();
                }
            }
        });
    }
    
    /**
     * Abre el formulario para crear un nuevo funcionario
     */
    private void abrirFormularioNuevo() {
        FormularioFuncionarioDialog dialog = new FormularioFuncionarioDialog(this, controller);
        dialog.setVisible(true);
        
        if (dialog.isGuardadoExitoso()) {
            cargarDatosTabla();
        }
    }
    
    /**
     * Edita el funcionario seleccionado en la tabla
     */
    private void editarFuncionarioSeleccionado() {
        int filaSeleccionada = tablaFuncionarios.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            mostrarMensaje("Por favor seleccione un funcionario de la tabla para editar.", 
                          "Seleccione un Funcionario", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String numeroId = (String) modeloTabla.getValueAt(filaSeleccionada, 1);
        
        try {
            Funcionario funcionario = controller.obtenerFuncionario(numeroId);
            FormularioFuncionarioDialog dialog = new FormularioFuncionarioDialog(this, controller, funcionario);
            dialog.setVisible(true);
            
            if (dialog.isGuardadoExitoso()) {
                cargarDatosTabla();
                resaltarFuncionarioEnTabla(numeroId);
            }
        } catch (FuncionarioNotFoundException e) {
            mostrarMensaje("El funcionario seleccionado ya no existe en el sistema.", 
                          "Funcionario No Encontrado", JOptionPane.WARNING_MESSAGE);
            cargarDatosTabla();
        } catch (DAOException e) {
            mostrarMensaje("Error al cargar el funcionario: " + e.getMessage(), 
                          "Error del Sistema", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Elimina el funcionario seleccionado
     */
    private void eliminarFuncionarioSeleccionado() {
        int filaSeleccionada = tablaFuncionarios.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            mostrarMensaje("Por favor seleccione un funcionario de la tabla para eliminar.", 
                          "Seleccione un Funcionario", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String numeroId = (String) modeloTabla.getValueAt(filaSeleccionada, 1);
        String nombreCompleto = modeloTabla.getValueAt(filaSeleccionada, 2) + " " + 
                                modeloTabla.getValueAt(filaSeleccionada, 3);
        
        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "⚠️ ¿Está seguro de que desea eliminar permanentemente al funcionario?\n\n" +
            "👤 " + nombreCompleto + "\n" +
            "🆔 ID: " + numeroId + "\n\n" +
            "Esta acción no se puede deshacer.",
            "Confirmar Eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            try {
                controller.eliminarFuncionario(numeroId);
                cargarDatosTabla();
                mostrarMensaje("El funcionario " + nombreCompleto + " ha sido eliminado correctamente.", 
                              "Funcionario Eliminado", JOptionPane.INFORMATION_MESSAGE);
            } catch (FuncionarioNotFoundException e) {
                mostrarMensaje("El funcionario que intenta eliminar ya no existe en el sistema.", 
                              "Funcionario No Encontrado", JOptionPane.WARNING_MESSAGE);
                cargarDatosTabla();
            } catch (DAOException e) {
                mostrarMensaje("Ocurrió un error al eliminar el funcionario: " + e.getMessage(), 
                              "Error del Sistema", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /**
     * Busca un funcionario por ID mediante un diálogo de entrada
     */
    private void buscarFuncionarioPorId() {
        String numeroId = JOptionPane.showInputDialog(
            this,
            "🔍 Ingrese el número de identificación del funcionario:",
            "Buscar Funcionario",
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (numeroId != null && !numeroId.trim().isEmpty()) {
            try {
                Funcionario funcionario = controller.obtenerFuncionario(numeroId.trim());
                resaltarFuncionarioEnTabla(numeroId.trim());
                mostrarMensaje("Funcionario encontrado: " + funcionario.getNombreCompleto(), 
                              "Búsqueda Exitosa", JOptionPane.INFORMATION_MESSAGE);
            } catch (FuncionarioNotFoundException e) {
                mostrarMensaje("No se encontró ningún funcionario con el número de identificación '" + numeroId.trim() + "'.\n" +
                              "Verifique que el número esté correcto.", 
                              "Funcionario No Encontrado", JOptionPane.WARNING_MESSAGE);
            } catch (DAOException e) {
                mostrarMensaje("Ocurrió un error durante la búsqueda: " + e.getMessage(), 
                              "Error de Búsqueda", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void resaltarFuncionarioEnTabla(String numeroId) {
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            if (numeroId.equals(modeloTabla.getValueAt(i, 1))) {
                tablaFuncionarios.setRowSelectionInterval(i, i);
                tablaFuncionarios.scrollRectToVisible(tablaFuncionarios.getCellRect(i, 0, true));
                break;
            }
        }
    }
    
    /**
     * Maneja la selección de funcionario en la tabla
     */
    private void cargarFuncionarioSeleccionado() {
        int filaSeleccionada = tablaFuncionarios.getSelectedRow();
        if (filaSeleccionada >= 0) {
           
        }
    }
    
    private void cargarDatosTabla() {
        try {
            List<Funcionario> funcionarios = controller.obtenerTodosFuncionarios();
            modeloTabla.setRowCount(0);
            
            for (Funcionario funcionario : funcionarios) {
                Object[] fila = {
                    funcionario.getTipoIdentificacion(),
                    funcionario.getNumeroIdentificacion(),
                    funcionario.getNombres(),
                    funcionario.getApellidos(),
                    funcionario.getEstadoCivil(),
                    funcionario.getSexo(),
                    funcionario.getTelefono()
                };
                modeloTabla.addRow(fila);
            }
            
            actualizarEstadisticas();
        } catch (DAOException e) {
            mostrarMensaje("Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Actualiza las estadísticas mostradas en la interfaz
     */
    private void actualizarEstadisticas() {
        int totalFuncionarios = modeloTabla.getRowCount();
        lblEstadisticas.setText("👥 Total funcionarios: " + totalFuncionarios);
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
            case JOptionPane.QUESTION_MESSAGE:
                icono = "❓ ";
                break;
        }
        
        JOptionPane.showMessageDialog(this, icono + mensaje, titulo, tipo);
    }
}