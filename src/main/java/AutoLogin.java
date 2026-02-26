import org.springframework.web.client.RestClient;

public class AutoLogin {
	RestClient restClient;
	
	public AutoLogin() {
		// TODO Auto-generated constructor stub
		super();
		this.restClient = RestClient.create();
	}
	
	public String request(String name){
		String requestLink="http://cs-hydra.centre.edu:9000/request/";
		String request=requestLink+name;
		String result = restClient.get() 
				.uri(request) 
				.retrieve() 
				.body(String.class);
		
		return result;
	}
	
	public String auth(String name, String password) {
		String authLink = "http://cs-hydra.centre.edu:9000/auth/";
		String access = authLink + name + "/" + password;
		
		String result = this.restClient.get()
				.uri(access)
				.retrieve()
				.body(String.class);
		return result;
	}
	public void login(String name) {
		String password = this.request(name);
		String result = this.auth(name, password);
		System.out.println(result);
	}
	public static void main(String[] args) {
		AutoLogin client = new AutoLogin();
		client.login("DOWEDO");
        
	}

}
