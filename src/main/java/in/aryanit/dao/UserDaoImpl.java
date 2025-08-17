package in.aryanit.dao;

import org.springframework.stereotype.Component;

@Component
public class UserDaoImpl implements IUserDao {

	@Override
	public boolean saveUser(String name, String email, String pwd) {
	
		System.out.println("Record inserted in database");
		return true;
	}

}
