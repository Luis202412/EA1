package org.example.model;

/**
 * Clase que representa la información académica de un funcionario
 */
public class InformacionAcademica {
    private String universidad;
    private String nivelEstudio; // Técnico, Tecnólogo, Profesional, Especialización, Maestría, Doctorado
    private String tituloEstudio;
    private int anioGraduacion;
    private String funcionarioId; // Referencia al funcionario
    
    public InformacionAcademica() {}
    
    public InformacionAcademica(String universidad, String nivelEstudio, String tituloEstudio, 
                               int anioGraduacion, String funcionarioId) {
        this.universidad = universidad;
        this.nivelEstudio = nivelEstudio;
        this.tituloEstudio = tituloEstudio;
        this.anioGraduacion = anioGraduacion;
        this.funcionarioId = funcionarioId;
    }
    
    public String getUniversidad() {
        return universidad;
    }
    
    public void setUniversidad(String universidad) {
        this.universidad = universidad;
    }
    
    public String getNivelEstudio() {
        return nivelEstudio;
    }
    
    public void setNivelEstudio(String nivelEstudio) {
        this.nivelEstudio = nivelEstudio;
    }
    
    public String getTituloEstudio() {
        return tituloEstudio;
    }
    
    public void setTituloEstudio(String tituloEstudio) {
        this.tituloEstudio = tituloEstudio;
    }
    
    public int getAnioGraduacion() {
        return anioGraduacion;
    }
    
    public void setAnioGraduacion(int anioGraduacion) {
        this.anioGraduacion = anioGraduacion;
    }
    
    public String getFuncionarioId() {
        return funcionarioId;
    }
    
    public void setFuncionarioId(String funcionarioId) {
        this.funcionarioId = funcionarioId;
    }
    
    @Override
    public String toString() {
        return "InformacionAcademica{" +
                "universidad='" + universidad + '\'' +
                ", nivelEstudio='" + nivelEstudio + '\'' +
                ", tituloEstudio='" + tituloEstudio + '\'' +
                ", anioGraduacion=" + anioGraduacion +
                ", funcionarioId='" + funcionarioId + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        InformacionAcademica that = (InformacionAcademica) obj;
        return universidad.equals(that.universidad) && 
               tituloEstudio.equals(that.tituloEstudio) &&
               funcionarioId.equals(that.funcionarioId);
    }
    
    @Override
    public int hashCode() {
        return (universidad + tituloEstudio + funcionarioId).hashCode();
    }
}