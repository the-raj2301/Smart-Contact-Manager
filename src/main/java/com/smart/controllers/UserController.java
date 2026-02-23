package com.smart.controllers;

import java.security.Principal;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.smart.dao.ContactRepository;
import com.smart.dao.UserRepository;
import com.smart.entities.User;
import com.smart.helper.Message;

import jakarta.validation.Valid;

@Controller
public class UserController {
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ContactRepository contactRepository;
	
	@Autowired
	private PasswordEncoder encoder;
	
	@GetMapping("/register")
	public String openSignUpPage(Model model) {
		model.addAttribute("title","Sign Up - Smart Contact Manager");
		model.addAttribute("user", new User());
		return "register";
	}
	
	@PostMapping("/register")
	public String registerUser(@Valid @ModelAttribute("user") User user, BindingResult bindingResult, Model model, @RequestParam(name = "termsCheck", defaultValue = "false") Boolean termsCheck) {
		try {
			if(!termsCheck) {
				model.addAttribute("error", "You must agree the terms and conditions");
				model.addAttribute("user", user);
				return "register";
			}
			
			if (bindingResult.hasErrors()) {
				model.addAttribute("user", user);
				return "register";
			}
			
			User byEmail = userRepository.findByEmail(user.getEmail());
			
			if (byEmail != null) {
				model.addAttribute("user", user);
				model.addAttribute("existed", "This email is already registered!");
				System.out.println("User is already registered!");
				model.addAttribute("message", new Message("User is already register!", "alert-warning"));
				return "register";
			}
			
			user.setPassword(encoder.encode(user.getPassword()));
			
			user.setEnabled(true);
			user.setProfileUrl("default.png");
			user.setRole("ROLE_USER");
			
			User saved = userRepository.save(user);
			
			System.out.println("User Resitered to the DB: " + saved);
			
			model.addAttribute("message", new Message("User registered successfully!", "alert-success"));
			
			return "register";
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Something is wrong during registration!");
			model.addAttribute("message", new Message("Something went wrong!", "alert-danger"));
			return "register";
		}
	}
	
	@GetMapping("/profile")
	public String showProfile(Principal pricipal, Model model) {
		
		String email = pricipal.getName();
		User user = userRepository.findByEmail(email);
		
		int contactCount = contactRepository.countByUser(user);
		
		model.addAttribute("contactCount", contactCount);
		model.addAttribute("user", user);
		System.out.println("User created at: " + user.getCreatedAt());
		model.addAttribute("title", "Profile - Smart Contact Manager");
		
		return "dashboard/profile";
	}
	

	@PostMapping("/dashboard/update-profile")
	public String updateProfile(@Valid @ModelAttribute User formUser, BindingResult result, Principal pricipal,  Model model, RedirectAttributes ra) {
		
		String email = pricipal.getName();
		User user = userRepository.findByEmail(email);
		
		model.addAttribute("user", user);
		model.addAttribute("title", "Update Profile - Profile");
		
		if (user == null) {
			ra.addFlashAttribute("error", "User Not Fount");
			return "redirect:/profile";
		}
		
		try {
			user.setName(formUser.getName());
			user.setEmail(formUser.getEmail());
			user.setAbout(formUser.getAbout());
			user.setUpdatedAt(LocalDateTime.now());
			
			userRepository.save(user);
			
			ra.addFlashAttribute("success", "Profile Has Been Updated Successfully");
			return "redirect:/profile";
			
		} catch (Exception e) {
			// TODO: handle exception
			ra.addFlashAttribute("error", "Something Went Wrong");
		}
		
		
		
		return "redirect:/profile";
	}
	
	// --------------------
	
	//   Setting Page
	
	// --------------------
	
	@GetMapping("/dashboard/settings/account")
	public String settingPage(Principal principal, Model model) {
		
		String email = principal.getName();
		User user = userRepository.findByEmail(email);
		
		model.addAttribute("user", user);
		model.addAttribute("title", "Setting - Dashboard");
		
		return "dashboard/account";
	}
	@GetMapping("/dashboard/settings/security")
	public String settingSecurityPage(Principal principal, Model model) {
		
		String email = principal.getName();
		User user = userRepository.findByEmail(email);
		
		model.addAttribute("user", user);
		model.addAttribute("title", "Setting - Dashboard");
		
		return "dashboard/security";
	}
	@GetMapping("/dashboard/settings/app")
	public String settingAppPage(Principal principal, Model model) {
		
		String email = principal.getName();
		User user = userRepository.findByEmail(email);
		
		model.addAttribute("user", user);
		model.addAttribute("title", "Setting - Dashboard");
		
		return "dashboard/app-setting";
	}
	
	
}
