package co.edu.poli.actividad3.servicios;

import co.edu.poli.actividad3.model.Moneda;
import java.util.List;

/**
 * Interfaz que define las operaciones CRUD para la gestión de objetos {@link Moneda}.
 */
public interface OperacionCRUD {

    /**
     * Agrega una moneda al sistema.
     *
     * @param moneda La moneda a agregar.
     */
    void agregar(Moneda moneda);

    /**
     * Lista todas las monedas almacenadas.
     *
     * @return Una lista con todas las monedas.
     */
    List<Moneda> listar();

    /**
     * Busca una moneda por su código de serie.
     *
     * @param codigoSerie El código de serie de la moneda a buscar.
     * @return La moneda encontrada, o {@code null} si no existe ninguna con ese código.
     */
    Moneda buscarPorCodigoSerie(String codigoSerie);

    /**
     * Elimina una moneda del sistema según su código de serie.
     *
     * @param codigoSerie El código de serie de la moneda a eliminar.
     * @return {@code true} si la moneda fue eliminada exitosamente, {@code false} si no se encontró.
     */
    boolean eliminar(String codigoSerie);
}


