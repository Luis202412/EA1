package org.example.model;

import java.time.LocalDate;

/**
 * Clase que representa un miembro del grupo familiar de un funcionario
 */
public class Familiar {
    private String tipoIdentificacion;
    private String numeroIdentificacion;
    private String nombres;
    private String apellidos;
    private String rol; // Esposo/a, Hijo/a, Padre, Madre, etc.
    private LocalDate fechaNacimiento;
    private String funcionarioId; // Referencia al funcionario
    
    public Familiar() {}
    
    public Familiar(String tipoIdentificacion, String numeroIdentificacion, String nombres, 
                   String apellidos, String rol, LocalDate fechaNacimiento, String funcionarioId) {
        this.tipoIdentificacion = tipoIdentificacion;
        this.numeroIdentificacion = numeroIdentificacion;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.rol = rol;
        this.fechaNacimiento = fechaNacimiento;
        this.funcionarioId = funcionarioId;
    }
    
    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }
    
    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }
    
    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }
    
    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }
    
    public String getNombres() {
        return nombres;
    }
    
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    
    public String getApellidos() {
        return apellidos;
    }
    
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    
    public String getRol() {
        return rol;
    }
    
    public void setRol(String rol) {
        this.rol = rol;
    }
    
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public String getFuncionarioId() {
        return funcionarioId;
    }
    
    public void setFuncionarioId(String funcionarioId) {
        this.funcionarioId = funcionarioId;
    }
    
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
    
    @Override
    public String toString() {
        return "Familiar{" +
                "tipoIdentificacion='" + tipoIdentificacion + '\'' +
                ", numeroIdentificacion='" + numeroIdentificacion + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", rol='" + rol + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", funcionarioId='" + funcionarioId + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Familiar familiar = (Familiar) obj;
        return numeroIdentificacion.equals(familiar.numeroIdentificacion);
    }
    
    @Override
    public int hashCode() {
        return numeroIdentificacion.hashCode();
    }
}