package Modelo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DocumentalTest {

    @Test
    public void testPruebaIngresoDocumentaleInvestigador() {
        // Caso Normal: Modificación o asignación tardía del investigador mediante el Setter
        Documental documental = new Documental("Egipto Antiguo", 90, "Historia", "Faraones");
        Investigador nuevoInvestigador = new Investigador("Zahi Hawass");
        
        documental.setDetective(nuevoInvestigador);
        
        assertEquals("Zahi Hawass", documental.getDetective().getNombre());
    }
}
