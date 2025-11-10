package org.example.util;

import org.example.exception.DatosInvalidosException;
import org.example.model.Funcionario;

import java.time.LocalDate;
import java.util.regex.Pattern;

/**
 * Clase utilitaria para validaciones de datos
 */
public class ValidadorDatos {
    
    private static final Pattern PATRON_TELEFONO = Pattern.compile("^[\\d\\s\\-\\+\\(\\)]{7,15}$");
    private static final Pattern PATRON_NOMBRES = Pattern.compile("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]{2,50}$");
    
    /**
     * Valida los datos básicos de un funcionario
     * @param funcionario El funcionario a validar
     * @throws DatosInvalidosException si algún dato es inválido
     */
    public static void validarFuncionario(Funcionario funcionario) throws DatosInvalidosException {
        if (funcionario == null) {
            throw new DatosInvalidosException("El funcionario no puede ser null");
        }
        
        validarTipoIdentificacion(funcionario.getTipoIdentificacion());
        validarNumeroIdentificacion(funcionario.getNumeroIdentificacion());
        validarNombres(funcionario.getNombres());
        validarApellidos(funcionario.getApellidos());
        validarEstadoCivil(funcionario.getEstadoCivil());
        validarSexo(funcionario.getSexo());
        validarDireccion(funcionario.getDireccion());
        validarTelefono(funcionario.getTelefono());
        validarFechaNacimiento(funcionario.getFechaNacimiento());
    }
    
    public static void validarTipoIdentificacion(String tipoIdentificacion) throws DatosInvalidosException {
        if (tipoIdentificacion == null || tipoIdentificacion.trim().isEmpty()) {
            throw new DatosInvalidosException("El tipo de identificación es obligatorio");
        }
        
        String tipo = tipoIdentificacion.trim().toUpperCase();
        if (!tipo.equals("CC") && !tipo.equals("CE") && !tipo.equals("TI") && !tipo.equals("PA")) {
            throw new DatosInvalidosException("Tipo de identificación debe ser CC, CE, TI o PA");
        }
    }
    
    public static void validarNumeroIdentificacion(String numeroIdentificacion) throws DatosInvalidosException {
        if (numeroIdentificacion == null || numeroIdentificacion.trim().isEmpty()) {
            throw new DatosInvalidosException("El número de identificación es obligatorio");
        }
        
        String numero = numeroIdentificacion.trim();
        if (numero.length() < 6 || numero.length() > 15) {
            throw new DatosInvalidosException("El número de identificación debe tener entre 6 y 15 caracteres");
        }
        
        if (!numero.matches("^[a-zA-Z0-9]+$")) {
            throw new DatosInvalidosException("El número de identificación solo puede contener letras y números");
        }
    }
    
    public static void validarNombres(String nombres) throws DatosInvalidosException {
        if (nombres == null || nombres.trim().isEmpty()) {
            throw new DatosInvalidosException("Los nombres son obligatorios");
        }
        
        if (!PATRON_NOMBRES.matcher(nombres.trim()).matches()) {
            throw new DatosInvalidosException("Los nombres solo pueden contener letras y espacios (2-50 caracteres)");
        }
    }
    
    public static void validarApellidos(String apellidos) throws DatosInvalidosException {
        if (apellidos == null || apellidos.trim().isEmpty()) {
            throw new DatosInvalidosException("Los apellidos son obligatorios");
        }
        
        if (!PATRON_NOMBRES.matcher(apellidos.trim()).matches()) {
            throw new DatosInvalidosException("Los apellidos solo pueden contener letras y espacios (2-50 caracteres)");
        }
    }
    
    public static void validarEstadoCivil(String estadoCivil) throws DatosInvalidosException {
        if (estadoCivil == null || estadoCivil.trim().isEmpty()) {
            throw new DatosInvalidosException("El estado civil es obligatorio");
        }
        
        String estado = estadoCivil.trim().toLowerCase();
        if (!estado.equals("soltero") && !estado.equals("casado") && !estado.equals("divorciado") && 
            !estado.equals("viudo") && !estado.equals("unión libre")) {
            throw new DatosInvalidosException("Estado civil debe ser: Soltero, Casado, Divorciado, Viudo o Unión Libre");
        }
    }
    
    public static void validarSexo(String sexo) throws DatosInvalidosException {
        if (sexo == null || sexo.trim().isEmpty()) {
            throw new DatosInvalidosException("El sexo es obligatorio");
        }
        
        String s = sexo.trim().toUpperCase();
        if (!s.equals("M") && !s.equals("F")) {
            throw new DatosInvalidosException("El sexo debe ser M (Masculino) o F (Femenino)");
        }
    }
    
    public static void validarDireccion(String direccion) throws DatosInvalidosException {
        if (direccion == null || direccion.trim().isEmpty()) {
            throw new DatosInvalidosException("La dirección es obligatoria");
        }
        
        if (direccion.trim().length() < 5 || direccion.trim().length() > 100) {
            throw new DatosInvalidosException("La dirección debe tener entre 5 y 100 caracteres");
        }
    }
    
    public static void validarTelefono(String telefono) throws DatosInvalidosException {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new DatosInvalidosException("El teléfono es obligatorio");
        }
        
        if (!PATRON_TELEFONO.matcher(telefono.trim()).matches()) {
            throw new DatosInvalidosException("El teléfono debe tener un formato válido (7-15 caracteres, números, espacios, -, +, paréntesis)");
        }
    }
    
    public static void validarFechaNacimiento(LocalDate fechaNacimiento) throws DatosInvalidosException {
        if (fechaNacimiento == null) {
            throw new DatosInvalidosException("La fecha de nacimiento es obligatoria");
        }
        
        LocalDate hoy = LocalDate.now();
        LocalDate fechaMinima = hoy.minusYears(80);
        LocalDate fechaMaxima = hoy.minusYears(18);
        
        if (fechaNacimiento.isBefore(fechaMinima)) {
            throw new DatosInvalidosException("La fecha de nacimiento no puede ser anterior a " + fechaMinima);
        }
        
        if (fechaNacimiento.isAfter(fechaMaxima)) {
            throw new DatosInvalidosException("El funcionario debe ser mayor de edad (mínimo 18 años)");
        }
    }
    
    /**
     * Valida que una cadena no sea null o vacía
     */
    public static boolean esTextoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
    
    /**
     * Normaliza un texto eliminando espacios extra
     */
    public static String normalizarTexto(String texto) {
        if (texto == null) return null;
        return texto.trim().replaceAll("\\s+", " ");
    }
}