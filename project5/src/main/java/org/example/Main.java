package org.example;

import org.example.view.FuncionarioPrincipalView;
import org.example.util.CargadorDatosEjemplo;

import javax.swing.*;

/**
 * Clase principal de la aplicación de gestión de funcionarios
 * Universidad Digital de Antioquia
 */
public class Main {
    public static void main(String[] args) {
        CargadorDatosEjemplo cargador = new CargadorDatosEjemplo();
        if (!cargador.existenDatos()) {
            cargador.cargarDatosEjemplo();
        }
        
        SwingUtilities.invokeLater(() -> {
            try {
                FuncionarioPrincipalView ventanaPrincipal = new FuncionarioPrincipalView();
                ventanaPrincipal.setVisible(true);
                System.out.println("Aplicación de Gestión de Funcionarios iniciada correctamente");
            } catch (Exception e) {
                System.err.println("Error al iniciar la aplicación: " + e.getMessage());
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, 
                    "Error al iniciar la aplicación: " + e.getMessage(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
