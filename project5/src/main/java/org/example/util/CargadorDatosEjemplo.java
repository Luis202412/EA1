package org.example.util;

import org.example.dao.FuncionarioDAO;
import org.example.dao.FuncionarioDAOImpl;
import org.example.exception.DAOException;
import org.example.exception.FuncionarioYaExisteException;
import org.example.model.Funcionario;
import org.example.model.Familiar;
import org.example.model.InformacionAcademica;

import java.time.LocalDate;

/**
 * Clase utilitaria para cargar datos de ejemplo en la aplicación
 */
public class CargadorDatosEjemplo {
    
    private FuncionarioDAO funcionarioDAO;
    
    public CargadorDatosEjemplo() {
        this.funcionarioDAO = new FuncionarioDAOImpl();
    }
    
    /**
     * Carga funcionarios de ejemplo en el sistema
     */
    public void cargarDatosEjemplo() {
        try {
            Funcionario func1 = new Funcionario(
                "CC", "12345678", "Juan Carlos", "Pérez González",
                "Casado", "M", "Calle 50 #25-30", "3001234567",
                LocalDate.of(1985, 5, 15)
            );
            
            func1.agregarFamiliar(new Familiar(
                "CC", "87654321", "María Elena", "Rodríguez Sánchez",
                "Esposa", LocalDate.of(1987, 8, 20), "12345678"
            ));
            
            func1.agregarFamiliar(new Familiar(
                "TI", "1098765432", "Sofía", "Pérez Rodríguez",
                "Hija", LocalDate.of(2010, 3, 12), "12345678"
            ));
            
            func1.agregarInformacionAcademica(new InformacionAcademica(
                "Universidad de Antioquia", "Profesional", "Ingeniería de Sistemas",
                2008, "12345678"
            ));
            
            func1.agregarInformacionAcademica(new InformacionAcademica(
                "Universidad EAFIT", "Especialización", "Especialización en Gerencia de Proyectos",
                2012, "12345678"
            ));
            
            funcionarioDAO.crear(func1);
            
            Funcionario func2 = new Funcionario(
                "CC", "23456789", "Ana Lucía", "Martínez López",
                "Soltero", "F", "Carrera 70 #45-18", "3109876543",
                LocalDate.of(1990, 11, 25)
            );
            
            func2.agregarInformacionAcademica(new InformacionAcademica(
                "Universidad Nacional", "Profesional", "Administración de Empresas",
                2013, "23456789"
            ));
            
            funcionarioDAO.crear(func2);
            
            Funcionario func3 = new Funcionario(
                "CE", "1234567890", "Carlos Eduardo", "Ramírez Vargas",
                "Viudo", "M", "Avenida 80 #12-45", "3157654321",
                LocalDate.of(1975, 2, 8)
            );
            
            func3.agregarFamiliar(new Familiar(
                "CC", "34567890", "Diego Alejandro", "Ramírez Gómez",
                "Hijo", LocalDate.of(2000, 6, 18), "1234567890"
            ));
            
            func3.agregarInformacionAcademica(new InformacionAcademica(
                "Universidad Pontificia Bolivariana", "Profesional", "Ingeniería Industrial",
                1998, "1234567890"
            ));
            
            func3.agregarInformacionAcademica(new InformacionAcademica(
                "Universidad de Medellín", "Maestría", "Maestría en Administración MBA",
                2005, "1234567890"
            ));
            
            funcionarioDAO.crear(func3);
            
            System.out.println("Datos de ejemplo cargados exitosamente");
            
        } catch (FuncionarioYaExisteException | DAOException e) {
            System.err.println("Error al cargar datos de ejemplo: " + e.getMessage());
        }
    }
    
    /**
     * Verifica si ya existen datos en el sistema
     */
    public boolean existenDatos() {
        try {
            return !funcionarioDAO.obtenerTodos().isEmpty();
        } catch (DAOException e) {
            return false;
        }
    }
}