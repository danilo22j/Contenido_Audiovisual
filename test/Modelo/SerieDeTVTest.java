package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SerieDeTVTest {

    @Test
    public void testPruebaSerieDeTv_y_Tempo_Episo() {
        SerieDeTV serie = new SerieDeTV("Breaking Bad", 50, "Drama", 5);
        
        // Composición: agregamos temporadas dinámicamente
        serie.agregarTemporada(1, 7);
        serie.agregarTemporada(2, 13);

        assertEquals(2, serie.getListaTemporadas().size());
        assertEquals(1, serie.getListaTemporadas().get(0).getNumero());
        assertEquals(7, serie.getListaTemporadas().get(0).getEpisodios());
    }
}
