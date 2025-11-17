package in.ashokit.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.ashokit.binding.LoginForm;
import in.ashokit.binding.SignUpForm;
import in.ashokit.binding.UnlockForm;
import in.ashokit.service.UserService;

@Controller
public class UserController {
    
	@Autowired
	private UserService userService;
	@GetMapping("/login")
	public String loginPage(Model model) {
		System.out.print("Login page loaded");
		model.addAttribute("loginForm",new LoginForm());
		return "login";
	}
	
	@PostMapping("/login")
	public String login(@ModelAttribute("loginForm") LoginForm form,Model model) {
		String status = userService.login(form);
		
		if(status.contains("UNLOCKED"))
		{
			return "redirect:/dashboard";
		}
		model.addAttribute("errMsg",status);
		
		return "login";
	}
	
	@PostMapping("/signup")
	public String handlesignup(@ModelAttribute("user") SignUpForm form,Model model) {
		
		boolean status=userService.singup(form);
		if(status)
		{
			model.addAttribute("succMsg","Account Created Check your Email and update the password");
			
		}else {
			model.addAttribute("errMsg","Choose unique email");
		}
		  model.addAttribute("user", new SignUpForm());
		return "signup";
	}
	
	@GetMapping("/unlock")
	public String unlockPage(@RequestParam String email,Model model) {
		
		UnlockForm unlockFormObject=new UnlockForm();
		unlockFormObject.setEmail(email);
		model.addAttribute("unlock",unlockFormObject);
		return "unlock";
	}
	
	@PostMapping("/unlock")
	public String unlockUserAccount(@ModelAttribute("unlock") UnlockForm unlock ,Model model)
	{
		System.out.print(unlock);
		
		if(unlock.getNewPwd().equals(unlock.getConfirmPwd()))
		{
			boolean status=userService.unlockAccount(unlock);
			if(status)
			{
				model.addAttribute("succMsg","Your account unlocked successfully");
			}
			else {
				model.addAttribute("errMsg","given temporary pwd is incorrect ");
			}
		}
		else {
			model.addAttribute("errMsg","new password and confirm pwd should be same");
		}
		return "unlock";
	}
	
	@GetMapping("/signup")
	public String signupPage(Model model) {
		model.addAttribute("user",new SignUpForm());
		
		return "signup";
	}
	@GetMapping("/forgot")
	public String forgotPage() {
	
		return "forgotpwd";
	}
	@PostMapping("/forgot")
	public String handleforgotPage(@RequestParam("email") String email, Model model)
	{
		boolean status=userService.forgotPwd(email);
		if(status)
		{
			model.addAttribute("succMsg","Password sent your email");
		}
		else {
			model.addAttribute("errMsg","Incorrect email Id ");
		}
		return "forgotpwd";
	}
	
}
