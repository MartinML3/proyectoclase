package co.edu.poli.actividad3.model;

/**
 * Representa un certificado con información sobre su año de emisión, país de origen,
 * código de serie, organismo emisor, fecha de emisión, cantidad de propietarios previos,
 * autenticidad y si es una edición limitada.
 */
public class Certificado {
    private int anio;
    private String pais;
    private String codigoSerie;
    private String organismoEmisor;
    private String fechaEmision;
    private int cantidadPropietariosPrevios;
    private boolean esAutentico;
    private boolean esEdicionLimitada;

    /**
     * Constructor que inicializa un certificado con todos sus atributos.
     *
     * @param anio Año de emisión del certificado.
     * @param pais País de origen del certificado.
     * @param codigoSerie Código de serie del certificado.
     * @param organismoEmisor Entidad que emite el certificado.
     * @param fechaEmision Fecha en la que se emitió el certificado.
     * @param cantidadPropietariosPrevios Número de propietarios anteriores del certificado.
     * @param esAutentico Indica si el certificado es auténtico.
     * @param esEdicionLimitada Indica si el certificado es una edición limitada.
     */
    public Certificado(int anio, String pais, String codigoSerie, String organismoEmisor, String fechaEmision,
                       int cantidadPropietariosPrevios, boolean esAutentico, boolean esEdicionLimitada) {
        this.anio = anio;
        this.pais = pais;
        this.codigoSerie = codigoSerie;
        this.organismoEmisor = organismoEmisor;
        this.fechaEmision = fechaEmision;
        this.cantidadPropietariosPrevios = cantidadPropietariosPrevios;
        this.esAutentico = esAutentico;
        this.esEdicionLimitada = esEdicionLimitada;
    }

    /**
     * Constructor vacío de la clase Certificado.
     */
    public Certificado() {}

    /**
     * Obtiene el año de emisión del certificado.
     * @return Año de emisión.
     */
    public int getAnio() { return anio; }

    /**
     * Establece el año de emisión del certificado.
     * @param anio Año de emisión.
     */
    public void setAnio(int anio) { this.anio = anio; }

    /**
     * Obtiene el país de origen del certificado.
     * @return País de origen.
     */
    public String getPais() { return pais; }

    /**
     * Establece el país de origen del certificado.
     * @param pais País de origen.
     */
    public void setPais(String pais) { this.pais = pais; }

    /**
     * Obtiene el código de serie del certificado.
     * @return Código de serie.
     */
    public String getCodigoSerie() { return codigoSerie; }

    /**
     * Establece el código de serie del certificado.
     * @param codigoSerie Código de serie.
     */
    public void setCodigoSerie(String codigoSerie) { this.codigoSerie = codigoSerie; }

    /**
     * Obtiene el organismo emisor del certificado.
     * @return Organismo emisor.
     */
    public String getOrganismoEmisor() { return organismoEmisor; }

    /**
     * Establece el organismo emisor del certificado.
     * @param organismoEmisor Organismo emisor.
     */
    public void setOrganismoEmisor(String organismoEmisor) { this.organismoEmisor = organismoEmisor; }

    /**
     * Obtiene la fecha de emisión del certificado.
     * @return Fecha de emisión.
     */
    public String getFechaEmision() { return fechaEmision; }

    /**
     * Establece la fecha de emisión del certificado.
     * @param fechaEmision Fecha de emisión.
     */
    public void setFechaEmision(String fechaEmision) { this.fechaEmision = fechaEmision; }

    /**
     * Obtiene la cantidad de propietarios previos del certificado.
     * @return Cantidad de propietarios anteriores.
     */
    public int getCantidadPropietariosPrevios() { return cantidadPropietariosPrevios; }

    /**
     * Establece la cantidad de propietarios previos del certificado.
     * @param cantidadPropietariosPrevios Cantidad de propietarios anteriores.
     */
    public void setCantidadPropietariosPrevios(int cantidadPropietariosPrevios) { this.cantidadPropietariosPrevios = cantidadPropietariosPrevios; }

    /**
     * Indica si el certificado es auténtico.
     * @return true si es auténtico, false en caso contrario.
     */
    public boolean isEsAutentico() { return esAutentico; }

    /**
     * Establece si el certificado es auténtico.
     * @param esAutentico true para indicar que es auténtico, false en caso contrario.
     */
    public void setEsAutentico(boolean esAutentico) { this.esAutentico = esAutentico; }

    /**
     * Indica si el certificado es una edición limitada.
     * @return true si es edición limitada, false en caso contrario.
     */
    public boolean isEsEdicionLimitada() { return esEdicionLimitada; }

    /**
     * Establece si el certificado es una edición limitada.
     * @param esEdicionLimitada true para indicar edición limitada, false en caso contrario.
     */
    public void setEsEdicionLimitada(boolean esEdicionLimitada) { this.esEdicionLimitada = esEdicionLimitada; }

    /**
     * Retorna una representación en cadena con los datos del certificado.
     * @return Cadena con los detalles del certificado.
     */
    @Override
    public String toString() {
        return "Datos del Certificado {" +
                "Año de emisión=" + anio +
                ", País de origen='" + pais + '\'' +
                ", Serie='" + codigoSerie + '\'' +
                ", Entidad emisora='" + organismoEmisor + '\'' +
                ", Fecha de emisión='" + fechaEmision + '\'' +
                ", Propietarios anteriores=" + cantidadPropietariosPrevios +
                ", Autenticidad=" + esAutentico +
                ", Edición limitada=" + esEdicionLimitada +
                '}';
    }
}



