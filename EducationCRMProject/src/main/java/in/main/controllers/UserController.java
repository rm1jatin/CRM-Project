package in.main.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.main.entity.User;
import in.main.services.UserService;

@Controller
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping({"/", "/index"})
	public String openIndexPage() {
		
		return "index";
	}
	
	@GetMapping("/login")
	public String openLoginPage() {
		
		return "login";
	}
	
	@GetMapping("/register")
	public String openRegisterPage(Model model) {
		
		model.addAttribute("user", new User());
		return "register";
	}
	
	
	@PostMapping("/regForm")
	public String handleRegForm(@ModelAttribute("user") User user, Model model) {
		
		boolean status = userService.registerUserService(user);
		if(status) {
			
			model.addAttribute("successMsg", "Registered Successfully");
			return "register";
		}
		else {
			
			model.addAttribute("errorMsg", "Registration failed due to some error");
			return "error";
		}
		
	}
}
