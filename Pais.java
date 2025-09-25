package co.edu.poli.actividad3.model;

/**
 * Representa un país con su código ISO, nombre oficial y ciudad principal.
 */
public class Pais {

    private String codigoIso;
    private String nombreOficial;
    private String ciudadPrincipal;

    /**
     * Constructor por defecto.
     */
    public Pais() {}

    /**
     * Constructor que inicializa el país con código ISO, nombre oficial y ciudad principal.
     *
     * @param codigoIso Código ISO del país.
     * @param nombreOficial Nombre oficial del país.
     * @param ciudadPrincipal Ciudad principal o capital del país.
     */
    public Pais(String codigoIso, String nombreOficial, String ciudadPrincipal) {
        this.codigoIso = codigoIso;
        this.nombreOficial = nombreOficial;
        this.ciudadPrincipal = ciudadPrincipal;
    }

    /**
     * Obtiene el código ISO del país.
     *
     * @return Código ISO.
     */
    public String getCodigoIso() {
        return codigoIso;
    }

    /**
     * Establece el código ISO del país.
     *
     * @param codigoIso Código ISO.
     */
    public void setCodigoIso(String codigoIso) {
        this.codigoIso = codigoIso;
    }

    /**
     * Obtiene el nombre oficial del país.
     *
     * @return Nombre oficial.
     */
    public String getNombreOficial() {
        return nombreOficial;
    }

    /**
     * Establece el nombre oficial del país.
     *
     * @param nombreOficial Nombre oficial.
     */
    public void setNombreOficial(String nombreOficial) {
        this.nombreOficial = nombreOficial;
    }

    /**
     * Obtiene la ciudad principal o capital del país.
     *
     * @return Ciudad principal.
     */
    public String getCiudadPrincipal() {
        return ciudadPrincipal;
    }

    /**
     * Establece la ciudad principal o capital del país.
     *
     * @param ciudadPrincipal Ciudad principal.
     */
    public void setCiudadPrincipal(String ciudadPrincipal) {
        this.ciudadPrincipal = ciudadPrincipal;
    }

    /**
     * Devuelve una representación en cadena con la información del país.
     *
     * @return Descripción del país.
     */
    @Override
    public String toString() {
        return "Información del País {" +
                "Código ISO='" + codigoIso + '\'' +
                ", Nombre='" + nombreOficial + '\'' +
                ", Capital o ciudad destacada='" + ciudadPrincipal + '\'' +
                '}';
    }
}
