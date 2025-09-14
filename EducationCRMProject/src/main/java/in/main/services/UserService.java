package in.main.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.main.entity.User;
import in.main.repositories.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	public boolean registerUserService(User user) {
		
		try 
		{
			
			userRepository.save(user);
			return true;
		} 
		
		catch (Exception e) 
		{
			
			e.printStackTrace();
			return false;
			
		}
		
	}
}
