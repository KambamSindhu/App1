package in.ashokit.Service;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.binding.LoginForm;
import in.ashokit.entity.User;
import in.ashokit.repo.UserRepo;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	HttpSession session;
	
	@Override
	public boolean registerUser(User user) {
	    
		
		User u=userRepo.findByEmail(user.getEmail());
		if(u!=null) { return false; }
		
		userRepo.save(user);
		return true;
	}
	@Override
	public boolean loginUser(LoginForm loginForm) {
		// TODO Auto-generated method stub
		User u=userRepo.findByEmail(loginForm.getEmail());
		if(u!=null) { 
		    if(u.getEmail().equals(loginForm.getEmail()) && u.getPwd().equals(loginForm.getPwd()))
		    {
		    	 session.setAttribute("userId", u.getUserId());
		    	return true;
		    }
		}
		
		return false;
	}

}
