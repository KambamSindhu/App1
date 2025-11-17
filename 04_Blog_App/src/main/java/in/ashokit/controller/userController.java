package in.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokit.Service.UserService;
import in.ashokit.binding.LoginForm;
import in.ashokit.entity.User;


@Controller
public class userController {
  
	@Autowired
	private UserService userService;
	
	@GetMapping("/login")
	public String loginPage(Model model)
	{
		 model.addAttribute("loginForm", new LoginForm());
		return "login";
	}
	@PostMapping("/login")
	public String handleloginPage(@ModelAttribute("loginForm") LoginForm loginForm,Model model)
	{
		
		 boolean status=userService.loginUser(loginForm);
			if(status)
			{			
		
				return "redirect:/dashboard";
				
			}else {
				model.addAttribute("errMsg","Check your email and password");
				model.addAttribute("loginForm",new LoginForm());
				return "login";
			}	
			
	}
	  @GetMapping("/dashboard")
	    public String dashboard() {
	        return "dashboard";   // this must match dashboard.html
	    }
	@GetMapping("/register")
	public String registerPage(Model model)
	{
		 
		model.addAttribute("user",new User());
		return "register";
	}
	
	@PostMapping("/register")
	public String handleregisterPage(@ModelAttribute("user") User user,Model model)
	{
		boolean status=userService.registerUser(user);
		if(status)
		{
			model.addAttribute("succMsg","Account Created ");
			model.addAttribute("user",new User());
			
		}else {
			model.addAttribute("errMsg","Choose unique email");
			model.addAttribute("user",new User());
		}
		
		return "register";
	}
}
