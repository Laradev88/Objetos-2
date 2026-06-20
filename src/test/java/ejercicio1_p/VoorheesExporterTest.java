package ejercicio1_p;


import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class VoorheesExporterTest {
	VoorheesExporter exporter;
	List<Socio> socios;
	
	@BeforeEach
	void setUp() throws Exception{
		exporter = new VoorheesExporter();
		socios = new ArrayList<>();
		socios.add(new Socio("Arya Stark","needle@stark.com","5234-5")); //le armo una lista aca o hay que usar la del objeto?
		socios.add(new Socio("Tyron Lannister","tyron@thelannisters.com","2345-2"));
	}
	
	@Test
	public void testExportar() {
		String sep = System.lineSeparator(); // esta bien crear ese esperado?

		String esperado =
		        "[" + sep +
		        "\t{" + sep +
		        "\t\t\"nombre\": \"Arya Stark\"," + sep +
		        "\t\t\"email\": \"needle@stark.com\"," + sep +
		        "\t\t\"legajo\": \"5234-5\"" + sep +
		        "\t}," + sep +
		        "\t{" + sep +
		        "\t\t\"nombre\": \"Tyron Lannister\"," + sep +
		        "\t\t\"email\": \"tyron@thelannisters.com\"," + sep +
		        "\t\t\"legajo\": \"2345-2\"" + sep +
		        "\t}" + sep +
		        "]";
		
		String resultado = exporter.exportar(socios);
		//System.out.println(resultado);
		assertEquals(esperado, resultado);
	}
	
	// testear lista vacia? aca o en biblioteca?
}
