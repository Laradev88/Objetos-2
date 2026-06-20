package ejercicio1_p;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test; 	

public class JsonTest {
	
	@Test
	public void testExportarConJsonSimple() {

	    Biblioteca b = new Biblioteca();
	    b.setExporter(new Json());

	    b.agregarSocio(new Socio("Arya Stark", "needle@stark.com", "5234-5"));

	    String resultado = b.exportarSocios();

	    assertTrue(resultado.contains("Arya Stark"));
	    assertTrue(resultado.contains("needle@stark.com"));
	    assertTrue(resultado.contains("5234-5"));
	}

}
