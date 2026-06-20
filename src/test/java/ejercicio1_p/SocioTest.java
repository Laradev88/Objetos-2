package ejercicio1_p;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class SocioTest {
	Socio arya, tyron;
	
	@BeforeEach
	void setUp() throws Exception {
		arya = new Socio("Arya Stark","needle@stark.com","5234-5");
		tyron = new Socio("Tyron Lannister","tyron@thelannisters.com","2345-2");
	}
	
	@Test
	public void testNombreCompleto() {
		assertEquals("Arya Stark", arya.getNombre());
		assertEquals("Tyron Lannister", tyron.getNombre());
	}

}
