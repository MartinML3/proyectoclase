package co.edu.poli.actividad3.servicios;

import co.edu.poli.actividad3.model.Moneda;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de la interfaz {@link OperacionCRUD} para operaciones CRUD sobre objetos {@link Moneda}.
 * <p>
 * Esta clase mantiene una lista interna de monedas y permite agregarlas, listarlas,
 * buscarlas por código de serie y eliminarlas.
 * </p>
 */
public class ImplOperacionCrud implements OperacionCRUD {

    private List<Moneda> monedas;

    /**
     * Constructor que inicializa la lista interna de monedas.
     */
    public ImplOperacionCrud() {
        monedas = new ArrayList<>();
    }

    /**
     * Agrega una nueva moneda a la lista.
     * 
     * @param moneda La moneda a agregar.
     */
    @Override
    public void agregar(Moneda moneda) {
        monedas.add(moneda);
        System.out.println(" Moneda agregada: " + moneda.getCodigoSerie());
    }

    /**
     * Devuelve la lista completa de monedas.
     * 
     * @return Lista de monedas.
     */
    @Override
    public List<Moneda> listar() {
        return monedas;
    }

    /**
     * Busca una moneda en la lista según su código de serie.
     * 
     * @param codigoSerie Código de serie de la moneda a buscar.
     * @return La moneda encontrada, o {@code null} si no existe ninguna con ese código.
     */
    @Override
    public Moneda buscarPorCodigoSerie(String codigoSerie) {
        for (Moneda m : monedas) {
            if (m.getCodigoSerie().equalsIgnoreCase(codigoSerie)) {
                return m;
            }
        }
        return null;
    }

    /**
     * Elimina una moneda de la lista según su código de serie.
     * 
     * @param codigoSerie Código de serie de la moneda a eliminar.
     * @return {@code true} si la moneda fue eliminada, {@code false} si no se encontró.
     */
    @Override
    public boolean eliminar(String codigoSerie) {
        Moneda encontrada = buscarPorCodigoSerie(codigoSerie);
        if (encontrada != null) {
            monedas.remove(encontrada);
            System.out.println(" Moneda eliminada: " + codigoSerie);
            return true;
        }
        return false;
    }
}


