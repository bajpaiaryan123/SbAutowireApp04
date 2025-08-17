package in.aryanit.service;

import org.springframework.stereotype.Component;

@Component
public class EmailService {
	
	public boolean sendEmail(String to, String subject, String body) {
		
		System.out.println("Email sent successfully");
		
		return true;
	}

}
