package co.edu.poli.actividad3.model;

/**
 * Representa el estado de conservación de un objeto, indicando si está en uso,
 * si pertenece a una colección, si está fuera de circulación, y su código de registro.
 */
public class Conservacion {
    private boolean enUso;
    private boolean perteneceAColeccion;
    private boolean fueraDeCirculacion;
    private String codigoRegistro;

    /**
     * Constructor vacío de la clase Conservacion.
     */
    public Conservacion() {}

    /**
     * Constructor que inicializa el estado de conservación con sus atributos.
     *
     * @param enUso Indica si el objeto está en uso.
     * @param perteneceAColeccion Indica si el objeto pertenece a una colección.
     * @param fueraDeCirculacion Indica si el objeto está fuera de circulación.
     * @param codigoRegistro Código de registro del estado de conservación.
     */
    public Conservacion(boolean enUso, boolean perteneceAColeccion, boolean fueraDeCirculacion, String codigoRegistro) {
        this.enUso = enUso;
        this.perteneceAColeccion = perteneceAColeccion;
        this.fueraDeCirculacion = fueraDeCirculacion;
        this.codigoRegistro = codigoRegistro;
    }

    /**
     * Indica si el objeto está en uso.
     * @return true si está en uso, false en caso contrario.
     */
    public boolean isEnUso() {
        return enUso;
    }

    /**
     * Establece si el objeto está en uso.
     * @param enUso true para indicar que está en uso, false en caso contrario.
     */
    public void setEnUso(boolean enUso) {
        this.enUso = enUso;
    }

    /**
     * Indica si el objeto pertenece a una colección.
     * @return true si pertenece a una colección, false en caso contrario.
     */
    public boolean isPerteneceAColeccion() {
        return perteneceAColeccion;
    }

    /**
     * Establece si el objeto pertenece a una colección.
     * @param perteneceAColeccion true para indicar que pertenece a una colección, false en caso contrario.
     */
    public void setPerteneceAColeccion(boolean perteneceAColeccion) {
        this.perteneceAColeccion = perteneceAColeccion;
    }

    /**
     * Indica si el objeto está fuera de circulación.
     * @return true si está fuera de circulación, false en caso contrario.
     */
    public boolean isFueraDeCirculacion() {
        return fueraDeCirculacion;
    }

    /**
     * Establece si el objeto está fuera de circulación.
     * @param fueraDeCirculacion true para indicar que está fuera de circulación, false en caso contrario.
     */
    public void setFueraDeCirculacion(boolean fueraDeCirculacion) {
        this.fueraDeCirculacion = fueraDeCirculacion;
    }

    /**
     * Obtiene el código de registro del estado de conservación.
     * @return Código de registro.
     */
    public String getCodigoRegistro() {
        return codigoRegistro;
    }

    /**
     * Establece el código de registro del estado de conservación.
     * @param codigoRegistro Código de registro.
     */
    public void setCodigoRegistro(String codigoRegistro) {
        this.codigoRegistro = codigoRegistro;
    }

    /**
     * Retorna una representación en cadena del estado de conservación.
     * @return Cadena con los detalles del estado de conservación.
     */
    @Override
    public String toString() {
        return "EstadoConservacion{" +
                "enUso=" + enUso +
                ", enColeccion=" + perteneceAColeccion +
                ", retirada=" + fueraDeCirculacion +
                ", codigo='" + codigoRegistro + '\'' +
                '}';
    }
}


