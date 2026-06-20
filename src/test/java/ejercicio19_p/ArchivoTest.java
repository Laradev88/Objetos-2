package ejercicio19_p;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ArchivoTest {

    private Archivo archivo;

    @BeforeEach
    void setUp() {

        archivo = new Archivo( "documento","txt" );
    }

    @Test
    void testOrdenNombreExtensionFecha() {

        InterfaceArchivo decorado = new D_Fecha_Creacion(new D_Extension(archivo));

        String esperado = "documento - txt - " + archivo.getFechaCreacion();

        assertEquals( esperado, decorado.prettyPrint());
    }
}