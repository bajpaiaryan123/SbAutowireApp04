package in.aryanit.service;

import org.springframework.stereotype.Component;

@Component
public class PwdService {

	public String encryptedPwd(String pwd) {
		
		System.out.println("Enter the pwd");
		
		return pwd;
	}
}
