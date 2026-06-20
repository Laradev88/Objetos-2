package ejercicio1_p;

import java.util.List;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

public class Json implements Exporter {
	

	@SuppressWarnings("unchecked")
	@Override
	public String exportar(List<Socio> socios) {
		JSONArray array = new JSONArray();

	    socios.stream()
	          .map(s -> {
	              JSONObject o = new JSONObject();
	              o.put("nombre", s.getNombre());
	              o.put("email", s.getEmail());
	              o.put("legajo", s.getLegajo());
	              return o;
	          })
	          .forEach(obj -> array.add(obj));

	    return array.toJSONString();
	}
		

}
