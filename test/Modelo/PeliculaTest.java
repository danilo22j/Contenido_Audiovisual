package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PeliculaTest {

    @Test
    public void testPruebaIngresoPelicula() {
        Pelicula p1 = new Pelicula("Peli 1", 120, "Accion", "Estudio A");
        Pelicula p2 = new Pelicula("Peli 2", 110, "Comedia", "Estudio B");

        // El ID de la segunda película debe ser exactamente el de la primera + 1
        assertEquals(p1.getId() + 1, p2.getId());
    }
}
