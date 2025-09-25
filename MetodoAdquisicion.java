package co.edu.poli.actividad3.model;

/**
 * Representa el método por el cual se adquirió un objeto, indicando si fue por subasta,
 * compra directa o recibido como regalo, además de su código de referencia.
 */
public class MetodoAdquisicion {

    private boolean adquiridoPorSubasta;
    private boolean adquiridoPorCompra;
    private boolean recibidoComoRegalo;
    private String codigoReferencia;

    /**
     * Constructor vacío de la clase MetodoAdquisicion.
     */
    public MetodoAdquisicion() {}

    /**
     * Constructor que inicializa el método de adquisición con sus atributos.
     *
     * @param adquiridoPorSubasta Indica si el objeto fue adquirido por subasta.
     * @param adquiridoPorCompra Indica si el objeto fue adquirido por compra directa.
     * @param recibidoComoRegalo Indica si el objeto fue recibido como regalo.
     * @param codigoReferencia Código de referencia del método de adquisición.
     */
    public MetodoAdquisicion(boolean adquiridoPorSubasta, boolean adquiridoPorCompra, boolean recibidoComoRegalo, String codigoReferencia) {
        this.adquiridoPorSubasta = adquiridoPorSubasta;
        this.adquiridoPorCompra = adquiridoPorCompra;
        this.recibidoComoRegalo = recibidoComoRegalo;
        this.codigoReferencia = codigoReferencia;
    }

    /**
     * Indica si el objeto fue adquirido por subasta.
     * @return true si fue adquirido por subasta, false en caso contrario.
     */
    public boolean isAdquiridoPorSubasta() {
        return adquiridoPorSubasta;
    }

    /**
     * Establece si el objeto fue adquirido por subasta.
     * @param adquiridoPorSubasta true para indicar que fue adquirido por subasta, false en caso contrario.
     */
    public void setAdquiridoPorSubasta(boolean adquiridoPorSubasta) {
        this.adquiridoPorSubasta = adquiridoPorSubasta;
    }

    /**
     * Indica si el objeto fue adquirido por compra directa.
     * @return true si fue adquirido por compra, false en caso contrario.
     */
    public boolean isAdquiridoPorCompra() {
        return adquiridoPorCompra;
    }

    /**
     * Establece si el objeto fue adquirido por compra directa.
     * @param adquiridoPorCompra true para indicar que fue adquirido por compra, false en caso contrario.
     */
    public void setAdquiridoPorCompra(boolean adquiridoPorCompra) {
        this.adquiridoPorCompra = adquiridoPorCompra;
    }

    /**
     * Indica si el objeto fue recibido como regalo.
     * @return true si fue recibido como regalo, false en caso contrario.
     */
    public boolean isRecibidoComoRegalo() {
        return recibidoComoRegalo;
    }

    /**
     * Establece si el objeto fue recibido como regalo.
     * @param recibidoComoRegalo true para indicar que fue recibido como regalo, false en caso contrario.
     */
    public void setRecibidoComoRegalo(boolean recibidoComoRegalo) {
        this.recibidoComoRegalo = recibidoComoRegalo;
    }

    /**
     * Obtiene el código de referencia del método de adquisición.
     * @return Código de referencia.
     */
    public String getCodigoReferencia() {
        return codigoReferencia;
    }

    /**
     * Establece el código de referencia del método de adquisición.
     * @param codigoReferencia Código de referencia.
     */
    public void setCodigoReferencia(String codigoReferencia) {
        this.codigoReferencia = codigoReferencia;
    }

    /**
     * Retorna una representación en cadena con los detalles del método de adquisición.
     * @return Cadena con la información del método de adquisición.
     */
    @Override
    public String toString() {
        return "Origen de Adquisición {" +
                "Subasta=" + adquiridoPorSubasta +
                ", Compra directa=" + adquiridoPorCompra +
                ", Obsequio=" + recibidoComoRegalo +
                ", Código de registro='" + codigoReferencia + '\'' +
                '}';
    }
}
