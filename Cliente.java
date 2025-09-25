package co.edu.poli.actividad3.vista;

import co.edu.poli.actividad3.model.*;
import co.edu.poli.actividad3.africa.ChelinKeniano;
import co.edu.poli.actividad3.servicios.*;

/**
 * Clase principal para la ejecución y prueba del sistema de monedas.
 * Demuestra creación de objetos, uso de herencia, polimorfismo y operaciones CRUD.
 */
public class Cliente {

    /**
     * Método principal que ejecuta la aplicación.
     * 
     * @param args Argumentos de línea de comando (no utilizados).
     */
    public static void main(String[] args) {

        Pais pais = new Pais("COL", "Colombia", "Bogotá");
        Conservacion estado = new Conservacion(false, true, true, "C-001");
        Propietario duenio = new Propietario("Laura Gómez", "987654321", "Colombia", "2022-05-10");
        Certificado certificado = new Certificado(2020, "Colombia", "CERT-98765", "Banco Central", "2020-11-15", 2, true, false);
        MetodoAdquisicion adquisicion = new MetodoAdquisicion(true, false, false, "M-123");

        Moneda moneda = new Moneda(
            1950, 20, 20.0, "Alta", "Plata", "MON-001",
            2.5, 12.4, "Circular", 28.5,
            pais, estado, duenio, certificado, adquisicion
        );
        MonedaAfricana monedaAfricana = new MonedaAfricana(
            1965, 50, 50.0, "Rara", "Oro", "MON-AF01",
            3.0, 15.8, "Circular", 30.0,
            pais, estado, duenio, certificado, adquisicion,
            1200
        );
        ChelinKeniano chelin = new ChelinKeniano(
            1980, 10, 10.0, "Común", "Níquel", "KEN-001",
            2.0, 10.0, "Circular", 26.0,
            pais, estado, duenio, certificado, adquisicion,
            8000
        );

        // === Uso de CRUD ===
        OperacionCRUD crud = new ImplOperacionCrud();

        // Agregar monedas
        crud.agregar(moneda);
        crud.agregar(monedaAfricana);
        crud.agregar(chelin);

        // Listar monedas
        System.out.println("\n=== Lista de Monedas (CRUD) ===");
        for (Moneda m : crud.listar()) {
            System.out.println("Moneda: " + m.getCodigoSerie() + " -> " + m.obtenerDescripcion());
        }

        // Buscar moneda
        System.out.println("\n=== Buscar Moneda ===");
        Moneda buscada = crud.buscarPorCodigoSerie("MON-AF01");
        if (buscada != null) {
            System.out.println("Encontrada: " + buscada.getCodigoSerie() + " -> " + buscada.obtenerDescripcion());
        } else {
            System.out.println("No se encontró la moneda.");
        }

        // Eliminar moneda
        System.out.println("\n=== Eliminar Moneda ===");
        crud.eliminar("KEN-001");

        // Listar otra vez
        System.out.println("\n=== Lista después de eliminación ===");
        for (Moneda m : crud.listar()) {
            System.out.println("Moneda: " + m.getCodigoSerie() + " -> " + m.obtenerDescripcion());
        }

        // === Polimorfismo (se mantiene tu ejemplo original) ===
        System.out.println("\n=== Polimorfismo ===");
        System.out.println(monedaAfricana.obtenerDescripcion(0.035));
        Moneda monedaRetornada = obtenerMoneda();
        System.out.println("Moneda retornada desde método: " + monedaRetornada);
    }

    /**
     * Método que retorna un objeto de tipo Moneda.
     * Utilizado para demostrar polimorfismo y retorno de objetos.
     *
     * @return Una instancia de Moneda con datos precargados.
     */
    public static Moneda obtenerMoneda() {
        return new Moneda(
            2000, 10, 10.0, "Común", "Cobre", "MON-002",
            2.0, 10.0, "Circular", 25.0,
            new Pais("USA", "Estados Unidos", "Washington"),
            new Conservacion(false, true, false, "C-002"),
            new Propietario("Juan Pérez", "123456789", "USA", "2023-06-12"),
            new Certificado(2000, "USA", "CERT-00001", "Federal Reserve", "2000-01-01", 0, true, false),
            new MetodoAdquisicion(true, false, false, "M-234")
        );
    }
}
