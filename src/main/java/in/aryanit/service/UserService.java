package in.aryanit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import in.aryanit.dao.IUserDao;

@Component
public class UserService {
	
	private IUserDao userDao;
	private PwdService pwdService;
	private EmailService emailService;
	
	

	public UserService(IUserDao userDao, PwdService pwdService, EmailService emailService) {
		super();
		this.userDao = userDao;
		this.pwdService = pwdService;
		this.emailService = emailService;
	}
	public void registerUser(String name, String email, String pwd) {
		
		String encryptPwd = pwdService.encryptedPwd(pwd);
		
		boolean isSaved = userDao.saveUser(name, email, encryptPwd);
		
		if(isSaved) {
			boolean isSent = emailService.sendEmail(email, "Test Subject", "Test Body");
			
			if(isSent) {
				System.out.println("user registration completed");
			}
		}
		
		
		
	}
	/*
	 * @Autowired public void setUserDao(IUserDao userDao) { this.userDao = userDao;
	 * }
	 * 
	 * @Autowired public void setPwdService(PwdService pwdService) { this.pwdService
	 * = pwdService; }
	 * 
	 * @Autowired public void setEmailService(EmailService emailService) {
	 * this.emailService = emailService; }
	 */
}
