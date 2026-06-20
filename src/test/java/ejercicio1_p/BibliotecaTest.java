package ejercicio1_p;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BibliotecaTest {
	Biblioteca biblioteca;
	Socio arya;
	
	@BeforeEach
	void setUp() throws Exception {
		biblioteca = new Biblioteca();
		arya = new Socio("Arya Stark","needle@stark.com","5234-5");
	}

	@Test
	public void testAgregarSocio() { //no se si es lo correcto para chequear que se agrego a la lista
		String resultado = biblioteca.exportarSocios();
		assertTrue(resultado.contains("Arya Stark"));
	}
	
	// public void testExportar() {} testeo en Voorhees, aca no deberia testear nada?
	// es necesario testear get/set??
}
