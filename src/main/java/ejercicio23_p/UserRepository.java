package ejercicio23_p;

import java.io.FileReader;
import java.util.List;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class UserRepository {

	@SuppressWarnings("unchecked")
	public PersistableUser findUserByUsername(String aUsername) {
		JSONParser parser = new JSONParser();
		try {
			List<JSONObject> usersData = (List<JSONObject>) parser.parse(new FileReader("users.json"));
			return usersData.stream()
				.filter(userData -> userData.get("username").equals(aUsername)).findFirst()
				.map(userData -> new Proxy((String) userData.get("username"), (String) userData.get("email")))
				.orElse(null);
		} catch (Exception e) {
			return null;
		}
	}

}// esta clase se usaria en un main, y retornaria el proxy del usuario solicitado