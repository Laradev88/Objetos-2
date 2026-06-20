package ejercicio23_p;

import java.util.ArrayList;
import java.util.List;

public class Proxy implements PersistableUser{
	private String username;
	private String email;
	
	private User user;
	
	public Proxy (String aUsername, String anEmail) {
		this.username = aUsername;
		this.email = anEmail;
	}
	
	public  List<Post> getPosts(){
		
		if(this.user == null) {
			this.user = new User(this.username, this.email);
			PostRepository repo = new PostRepository();
			List<Post> posts = repo.findPostsByUsername(this.username);
			this.user.addPosts(posts);
		}
		
		return this.user.getPosts();
	}
	
	public String getUsername() {
		return this.username;
	}

	public String getEmail() {
		return this.email;
	}

}
