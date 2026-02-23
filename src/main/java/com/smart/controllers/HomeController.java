package com.smart.controllers;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.smart.dao.ContactRepository;
import com.smart.dao.UserRepository;
import com.smart.entities.Contact;
import com.smart.entities.User;

@Controller
public class HomeController {

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	private ContactRepository contactRepository;

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("title", "Home - Smart Contact Manager");
		return "home";
	}

	@GetMapping("/about")
	public String about(Model model) {
		model.addAttribute("title", "About - Smart Contact Manager");
		return "about";
	}

	@GetMapping("/contact")
	public String contact(Model model) {
		model.addAttribute("title", "Contact - Smart Contact Manager");
		return "contact";
	}

	@GetMapping("/login")
	public String login(Model model) {
		model.addAttribute("title", "Login - Smart Contact Manager");
		model.addAttribute("user", new User());
		return "login";
	}

	@GetMapping("/dashboard")
	public String dashboard(Model model, Principal principal) {
		
		
		model.addAttribute("title", "Raj - Dashboard");
		String email = principal.getName();
		User user = userRepository.findByEmail(email);
		
		int countByUser = contactRepository.countByUser(user);
		
		model.addAttribute("contactCount", countByUser);
		
		model.addAttribute("user", user);
		return "dashboard/dashboard";
	}

}
