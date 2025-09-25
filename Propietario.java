package co.edu.poli.actividad3.model;

/**
 * Representa un propietario con sus datos personales y de registro.
 */
public class Propietario {

    private String nombreCompleto;
    private String numeroIdentificacion;
    private String paisResidencia;
    private String fechaRegistro;

    /**
     * Constructor por defecto.
     */
    public Propietario() {}

    /**
     * Constructor que inicializa un propietario con su nombre completo, número de identificación,
     * país de residencia y fecha de registro.
     *
     * @param nombreCompleto Nombre completo del propietario.
     * @param numeroIdentificacion Número de identificación del propietario.
     * @param paisResidencia País de residencia del propietario.
     * @param fechaRegistro Fecha en que se registró el propietario.
     */
    public Propietario(String nombreCompleto, String numeroIdentificacion, String paisResidencia, String fechaRegistro) {
        this.nombreCompleto = nombreCompleto;
        this.numeroIdentificacion = numeroIdentificacion;
        this.paisResidencia = paisResidencia;
        this.fechaRegistro = fechaRegistro;
    }

    /**
     * Obtiene el nombre completo del propietario.
     *
     * @return Nombre completo.
     */
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * Establece el nombre completo del propietario.
     *
     * @param nombreCompleto Nombre completo.
     */
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    /**
     * Obtiene el número de identificación del propietario.
     *
     * @return Número de identificación.
     */
    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    /**
     * Establece el número de identificación del propietario.
     *
     * @param numeroIdentificacion Número de identificación.
     */
    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

    /**
     * Obtiene el país de residencia del propietario.
     *
     * @return País de residencia.
     */
    public String getPaisResidencia() {
        return paisResidencia;
    }

    /**
     * Establece el país de residencia del propietario.
     *
     * @param paisResidencia País de residencia.
     */
    public void setPaisResidencia(String paisResidencia) {
        this.paisResidencia = paisResidencia;
    }

    /**
     * Obtiene la fecha de registro del propietario.
     *
     * @return Fecha de registro.
     */
    public String getFechaRegistro() {
        return fechaRegistro;
    }

    /**
     * Establece la fecha de registro del propietario.
     *
     * @param fechaRegistro Fecha de registro.
     */
    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    /**
     * Devuelve una representación en cadena con los datos del propietario.
     *
     * @return Descripción del propietario.
     */
    @Override
    public String toString() {
        return "Datos del Propietario {" +
                "Nombre='" + nombreCompleto + '\'' +
                ", ID='" + numeroIdentificacion + '\'' +
                ", País de residencia='" + paisResidencia + '\'' +
                ", Fecha de registro='" + fechaRegistro + '\'' +
                '}';
    }
}
