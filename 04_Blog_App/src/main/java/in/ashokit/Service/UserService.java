package in.ashokit.Service;
import in.ashokit.binding.LoginForm;
import in.ashokit.entity.User;


public interface UserService {
      
	public boolean registerUser(User user);
	public boolean loginUser(LoginForm loginForm);
}
