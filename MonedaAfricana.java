package co.edu.poli.actividad3.model;

/**
 * Representa una moneda de origen africano que extiende la clase Moneda.
 * Añade el atributo cantidadEjemplares para indicar el número de ejemplares registrados.
 */
public class MonedaAfricana extends Moneda {

    private int cantidadEjemplares;

    /**
     * Constructor por defecto que llama al constructor por defecto de la clase base.
     */
    public MonedaAfricana() {
        super();
    }

    /**
     * Constructor que inicializa todos los atributos heredados y propios,
     * incluyendo la cantidad de ejemplares registrados de esta moneda africana.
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
     * @param cantidadEjemplares Número de ejemplares registrados.
     */
    public MonedaAfricana(int anioEmision, int valorNominal, double cantidadFacial, String nivelRareza, String tipoMaterial,
                          String codigoSerie, double longitud, double masa, String contorno, double medidaDiametro,
                          Pais paisOrigen, Conservacion estadoConservacion, Propietario duenioActual,
                          Certificado documentoCertificacion, MetodoAdquisicion formaAdquisicion,
                          int cantidadEjemplares) {
        super(anioEmision, valorNominal, cantidadFacial, nivelRareza, tipoMaterial,
              codigoSerie, longitud, masa, contorno, medidaDiametro,
              paisOrigen, estadoConservacion, duenioActual,
              documentoCertificacion, formaAdquisicion);
        this.cantidadEjemplares = cantidadEjemplares;
    }

    /**
     * Obtiene la cantidad de ejemplares registrados de esta moneda africana.
     * @return Cantidad de ejemplares.
     */
    public int getCantidadEjemplares() {
        return cantidadEjemplares;
    }

    /**
     * Establece la cantidad de ejemplares registrados de esta moneda africana.
     * @param cantidadEjemplares Cantidad de ejemplares.
     */
    public void setCantidadEjemplares(int cantidadEjemplares) {
        this.cantidadEjemplares = cantidadEjemplares;
    }

    /**
     * Método sobrecargado que devuelve una descripción de la moneda africana,
     * incluyendo la cantidad de ejemplares y el valor ajustado según una tasa de inflación.
     *
     * @param inflacion Tasa de inflación a aplicar sobre el valor nominal.
     * @return Descripción con valor ajustado por inflación.
     */
    public String obtenerDescripcion(double inflacion) {
        double valorAjustado = getValorNominal() * (1 + inflacion);
        return "Moneda africana. Ejemplares registrados: " + cantidadEjemplares +
               ". Valor ajustado con inflación: " + String.format("%.2f", valorAjustado);
    }

    /**
     * Devuelve la representación en cadena de texto de la moneda africana,
     * agregando la cantidad de ejemplares a la descripción base.
     * @return Descripción completa de la moneda africana.
     */
    @Override
    public String toString() {
        return super.toString() + ", cantidad de ejemplares: " + cantidadEjemplares;
    }

    /**
     * Obtiene el valor nominal de la moneda (método que llama al getter de la clase base).
     * @return Valor nominal.
     */
    public double getValorNominal () {
        return super.getValorNominal();
    }
}
