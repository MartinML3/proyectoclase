package co.edu.poli.actividad3.model;

/**
 * Representa una moneda con sus atributos físicos, de procedencia,
 * estado de conservación, propietario, certificación y método de adquisición.
 * Incluye también un código único generado a partir de la serie y año de emisión.
 */
public class Moneda {

    private int anioEmision;
    private int valorNominal;
    private double cantidadFacial;
    private String nivelRareza;
    private String tipoMaterial;
    private String codigoSerie;
    private double longitud;
    private double masa;
    private String contorno;
    private double medidaDiametro;

    private Pais paisOrigen;
    private Conservacion estadoConservacion;
    private Propietario duenioActual;
    private Certificado documentoCertificacion;
    private MetodoAdquisicion formaAdquisicion;

    // Atributo final
    private final String codigoUnico;

    /**
     * Constructor por defecto que asigna un valor por defecto al código único.
     */
    public Moneda() {
        this.codigoUnico = "DEFAULT";  // El valor final debe asignarse en el constructor
    }

    /**
     * Constructor que inicializa todos los atributos de la moneda, incluyendo
     * la generación del código único basado en la serie y el año de emisión.
     *
     * @param anioEmision Año en que se emitió la moneda.
     * @param valorNominal Valor nominal de la moneda.
     * @param cantidadFacial Cantidad facial de la moneda.
     * @param nivelRareza Nivel de rareza de la moneda.
     * @param tipoMaterial Material del que está hecha la moneda.
     * @param codigoSerie Código de serie de la moneda.
     * @param longitud Longitud física de la moneda.
     * @param masa Masa o peso de la moneda.
     * @param contorno Forma o contorno de la moneda.
     * @param medidaDiametro Diámetro de la moneda.
     * @param paisOrigen País de origen de la moneda.
     * @param estadoConservacion Estado de conservación de la moneda.
     * @param duenioActual Propietario actual de la moneda.
     * @param documentoCertificacion Certificado de autenticidad de la moneda.
     * @param formaAdquisicion Método mediante el cual se adquirió la moneda.
     */
    public Moneda(int anioEmision, int valorNominal, double cantidadFacial, String nivelRareza, String tipoMaterial,
                  String codigoSerie, double longitud, double masa, String contorno, double medidaDiametro,
                  Pais paisOrigen, Conservacion estadoConservacion, Propietario duenioActual,
                  Certificado documentoCertificacion, MetodoAdquisicion formaAdquisicion) {

        this.anioEmision = anioEmision;
        this.valorNominal = valorNominal;
        this.cantidadFacial = cantidadFacial;
        this.nivelRareza = nivelRareza;
        this.tipoMaterial = tipoMaterial;
        this.codigoSerie = codigoSerie;
        this.longitud = longitud;
        this.masa = masa;
        this.contorno = contorno;
        this.medidaDiametro = medidaDiametro;
        this.paisOrigen = paisOrigen;
        this.estadoConservacion = estadoConservacion;
        this.duenioActual = duenioActual;
        this.documentoCertificacion = documentoCertificacion;
        this.formaAdquisicion = formaAdquisicion;
        this.codigoUnico = codigoSerie + "-" + anioEmision; // Asignación del valor final
    }

    // ============================
    // Getters y Setters
    // ============================

    /**
     * Obtiene el año de emisión de la moneda.
     * @return Año de emisión.
     */
    public int getAnioEmision() {
        return anioEmision;
    }

    /**
     * Establece el año de emisión de la moneda.
     * @param anioEmision Año de emisión.
     */
    public void setAnioEmision(int anioEmision) {
        this.anioEmision = anioEmision;
    }

    /**
     * Obtiene el valor nominal de la moneda.
     * @return Valor nominal.
     */
    public double getValorNominal() {
        return valorNominal;
    }

    /**
     * Establece el valor nominal de la moneda.
     * @param valorNominal Valor nominal.
     */
    public void setValorNominal(int valorNominal) {
        this.valorNominal = valorNominal;
    }

    /**
     * Obtiene la cantidad facial de la moneda.
     * @return Cantidad facial.
     */
    public double getCantidadFacial() {
        return cantidadFacial;
    }

    /**
     * Establece la cantidad facial de la moneda.
     * @param cantidadFacial Cantidad facial.
     */
    public void setCantidadFacial(double cantidadFacial) {
        this.cantidadFacial = cantidadFacial;
    }

    /**
     * Obtiene el nivel de rareza de la moneda.
     * @return Nivel de rareza.
     */
    public String getNivelRareza() {
        return nivelRareza;
    }

    /**
     * Establece el nivel de rareza de la moneda.
     * @param nivelRareza Nivel de rareza.
     */
    public void setNivelRareza(String nivelRareza) {
        this.nivelRareza = nivelRareza;
    }

    /**
     * Obtiene el tipo de material de la moneda.
     * @return Tipo de material.
     */
    public String getTipoMaterial() {
        return tipoMaterial;
    }

    /**
     * Establece el tipo de material de la moneda.
     * @param tipoMaterial Tipo de material.
     */
    public void setTipoMaterial(String tipoMaterial) {
        this.tipoMaterial = tipoMaterial;
    }

    /**
     * Obtiene el código de serie de la moneda.
     * @return Código de serie.
     */
    public String getCodigoSerie() {
        return codigoSerie;
    }

    /**
     * Establece el código de serie de la moneda.
     * @param codigoSerie Código de serie.
     */
    public void setCodigoSerie(String codigoSerie) {
        this.codigoSerie = codigoSerie;
    }

    /**
     * Obtiene la longitud física de la moneda.
     * @return Longitud.
     */
    public double getLongitud() {
        return longitud;
    }

    /**
     * Establece la longitud física de la moneda.
     * @param longitud Longitud.
     */
    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }

    /**
     * Obtiene la masa o peso de la moneda.
     * @return Masa.
     */
    public double getMasa() {
        return masa;
    }

    /**
     * Establece la masa o peso de la moneda.
     * @param masa Masa.
     */
    public void setMasa(double masa) {
        this.masa = masa;
    }

    /**
     * Obtiene la forma o contorno de la moneda.
     * @return Contorno.
     */
    public String getContorno() {
        return contorno;
    }

    /**
     * Establece la forma o contorno de la moneda.
     * @param contorno Contorno.
     */
    public void setContorno(String contorno) {
        this.contorno = contorno;
    }

    /**
     * Obtiene la medida de diámetro de la moneda.
     * @return Medida del diámetro.
     */
    public double getMedidaDiametro() {
        return medidaDiametro;
    }

    /**
     * Establece la medida de diámetro de la moneda.
     * @param medidaDiametro Medida del diámetro.
     */
    public void setMedidaDiametro(double medidaDiametro) {
        this.medidaDiametro = medidaDiametro;
    }

    /**
     * Obtiene el país de origen de la moneda.
     * @return País de origen.
     */
    public Pais getPaisOrigen() {
        return paisOrigen;
    }

    /**
     * Establece el país de origen de la moneda.
     * @param paisOrigen País de origen.
     */
    public void setPaisOrigen(Pais paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    /**
     * Obtiene el estado de conservación de la moneda.
     * @return Estado de conservación.
     */
    public Conservacion getEstadoConservacion() {
        return estadoConservacion;
    }

    /**
     * Establece el estado de conservación de la moneda.
     * @param estadoConservacion Estado de conservación.
     */
    public void setEstadoConservacion(Conservacion estadoConservacion) {
        this.estadoConservacion = estadoConservacion;
    }

    /**
     * Obtiene el propietario actual de la moneda.
     * @return Dueño actual.
     */
    public Propietario getDuenioActual() {
        return duenioActual;
    }

    /**
     * Establece el propietario actual de la moneda.
     * @param duenioActual Dueño actual.
     */
    public void setDuenioActual(Propietario duenioActual) {
        this.duenioActual = duenioActual;
    }

    /**
     * Obtiene el certificado de autenticidad de la moneda.
     * @return Certificado.
     */
    public Certificado getDocumentoCertificacion() {
        return documentoCertificacion;
    }

    /**
     * Establece el certificado de autenticidad de la moneda.
     * @param documentoCertificacion Certificado.
     */
    public void setDocumentoCertificacion(Certificado documentoCertificacion) {
        this.documentoCertificacion = documentoCertificacion;
    }

    /**
     * Obtiene el método de adquisición de la moneda.
     * @return Método de adquisición.
     */
    public MetodoAdquisicion getFormaAdquisicion() {
        return formaAdquisicion;
    }

    /**
     * Establece el método de adquisición de la moneda.
     * @param formaAdquisicion Método de adquisición.
     */
    public void setFormaAdquisicion(MetodoAdquisicion formaAdquisicion) {
        this.formaAdquisicion = formaAdquisicion;
    }

    /**
     * Obtiene el código único de la moneda, generado a partir de la serie y año de emisión.
     * @return Código único.
     */
    public String getCodigoUnico() {
        return codigoUnico;
    }

    // ============================
    // Métodos propios
    // ============================

    /**
     * Calcula la edad actual de la moneda con base en el año de emisión y el año actual.
     * @return Edad actual de la moneda en años.
     */
    public int getEdadActual() {
        return java.time.Year.now().getValue() - this.anioEmision;
    }

    /**
     * Proporciona una descripción básica de la moneda.
     * Método que puede ser sobrescrito por subclases.
     * @return Descripción de la moneda.
     */
    public String obtenerDescripcion() {
        return "Esta pieza fue acuñada en " + paisOrigen;
    }

    /**
     * Sobrecarga del método obtenerDescripcion que incluye la cantidad de ejemplares conocidos.
     * @param cantidadEjemplares Número de ejemplares conocidos.
     * @return Descripción detallada de la moneda.
     */
    public String obtenerDescripcion(int cantidadEjemplares) {
        return "Moneda registrada. Número de ejemplares conocidos: " + cantidadEjemplares;
    }
}
