package org.example.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un funcionario de la universidad
 */
public class Funcionario {
    private String tipoIdentificacion;
    private String numeroIdentificacion;
    private String nombres;
    private String apellidos;
    private String estadoCivil;
    private String sexo;
    private String direccion;
    private String telefono;
    private LocalDate fechaNacimiento;
    
    private List<Familiar> grupoFamiliar;
    private List<InformacionAcademica> informacionAcademica;
    
    public Funcionario() {
        this.grupoFamiliar = new ArrayList<>();
        this.informacionAcademica = new ArrayList<>();
    }
    
    public Funcionario(String tipoIdentificacion, String numeroIdentificacion, String nombres, 
                      String apellidos, String estadoCivil, String sexo, String direccion, 
                      String telefono, LocalDate fechaNacimiento) {
        this();
        this.tipoIdentificacion = tipoIdentificacion;
        this.numeroIdentificacion = numeroIdentificacion;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.estadoCivil = estadoCivil;
        this.sexo = sexo;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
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
    
    public String getEstadoCivil() {
        return estadoCivil;
    }
    
    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }
    
    public String getSexo() {
        return sexo;
    }
    
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    
    public String getDireccion() {
        return direccion;
    }
    
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public List<Familiar> getGrupoFamiliar() {
        return grupoFamiliar;
    }
    
    public void setGrupoFamiliar(List<Familiar> grupoFamiliar) {
        this.grupoFamiliar = grupoFamiliar;
    }
    
    public List<InformacionAcademica> getInformacionAcademica() {
        return informacionAcademica;
    }
    
    public void setInformacionAcademica(List<InformacionAcademica> informacionAcademica) {
        this.informacionAcademica = informacionAcademica;
    }
    
    public void agregarFamiliar(Familiar familiar) {
        this.grupoFamiliar.add(familiar);
    }
    
    public void agregarInformacionAcademica(InformacionAcademica info) {
        this.informacionAcademica.add(info);
    }
    
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
    
    @Override
    public String toString() {
        return "Funcionario{" +
                "tipoIdentificacion='" + tipoIdentificacion + '\'' +
                ", numeroIdentificacion='" + numeroIdentificacion + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", estadoCivil='" + estadoCivil + '\'' +
                ", sexo='" + sexo + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Funcionario that = (Funcionario) obj;
        return numeroIdentificacion.equals(that.numeroIdentificacion);
    }
    
    @Override
    public int hashCode() {
        return numeroIdentificacion.hashCode();
    }
}