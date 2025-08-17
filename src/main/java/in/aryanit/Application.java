package in.aryanit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.aryanit.service.UserService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		
		
		ConfigurableApplicationContext context 
		                         = SpringApplication.run(Application.class, args);
		
		UserService userService = context.getBean(UserService.class);
		
		userService.registerUser("Aryan", "bajpaiaryan221@gmail.com", "bajpaia!123");
	}

}
