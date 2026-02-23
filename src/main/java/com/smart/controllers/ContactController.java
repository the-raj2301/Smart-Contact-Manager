package com.smart.controllers;

import java.security.Principal;
import java.util.List;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.bind.BindResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.smart.dao.ContactRepository;
import com.smart.dao.UserRepository;
import com.smart.entities.Contact;
import com.smart.entities.User;
import com.smart.helper.Message;

import jakarta.validation.Valid;

@Controller
public class ContactController {
	
	@Autowired
	private ContactRepository contactRepository;
	
	
	
	@Autowired
	private UserRepository userRepository;
	
	@GetMapping("/add-contact")
	public String showAddContact(Model model, Principal principal) {
		String email = principal.getName();
		User user = userRepository.findByEmail(email);

		model.addAttribute("title", "Add Contact");
		model.addAttribute("user", user);
		model.addAttribute("contact", new Contact());

		return "dashboard/add-contact";
	}
	
	@GetMapping("/contacts")
	public String showMyContacts(Model model, Principal principal) {
		
		try {
			String email = principal.getName();
			User user = userRepository.findByEmail(email);
			
			if (user == null) {
				model.addAttribute("message", new Message("No user found", "alert-danger"));
				return "dashboard/dashboard";
			}
			
			List<Contact> contacts = contactRepository.findByUser(user);
			
			model.addAttribute("contacts", contacts);
			
			model.addAttribute("title", "My Contact");
			model.addAttribute("user", user);
			
			return "dashboard/my-contacts";
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			System.out.println("Something error happened!");
			return "dashboard/dashboard";
		}

	}
	
	
	
	@GetMapping("/contact/{id}")
	public String viewContact(@PathVariable int id, Principal principal, Model model) {
		
		String email = principal.getName();
		User user = userRepository.findByEmail(email);
		
		model.addAttribute("user", user);
		
		Contact contact = contactRepository.findById(id).orElse(null);
		
		if (contact == null) {
			return "redirect:/contacts?error=notfound";
		}
		
		model.addAttribute("title", "view-contact");
		model.addAttribute("contact", contact);
		return "dashboard/contact-view";
	}
	
	@GetMapping("/contact/edit/{id}")
	public String editContact(@PathVariable int id, Principal principal, Model model) {
		
		String email = principal.getName();
		User user = userRepository.findByEmail(email);
		model.addAttribute("user", user);
		
		Contact contact = contactRepository.findById(id).orElse(null);
		model.addAttribute("contact", contact);
		model.addAttribute("title", "Edit-Contact");
		
		return "dashboard/edit-contact";
	}
	
	@PostMapping("contact/update/{id}")
	public String updateContact(@PathVariable int id, @Valid @ModelAttribute Contact contact, BindingResult result, Principal principal, Model model, RedirectAttributes ra) {
		
		String email = principal.getName();
		User user = userRepository.findByEmail(email);
		model.addAttribute("user", user);
		
		Contact existing = contactRepository.findById(id).orElse(null);
		
		
		
		if (existing == null) {
			System.out.println("Contact not found");
			ra.addAttribute("error", "Contact Not Found!");
			return "redirect:/dashboard/contacts?error=notfound";
		}
		
		System.out.println("Contact found" + existing.getName());
		
		if (result.hasErrors()) {
			model.addAttribute("message", new Message("Validation Failed! Try Again", "alert-danger"));
			model.addAttribute("contact", contact);
			return "dashboard/edit-contact";
		}
		
		
		
		try {
			
			existing.setName(contact.getName());
			existing.setNickName(contact.getNickName());
			existing.setEmail(contact.getEmail());
			existing.setPhone(contact.getPhone());
			existing.setWork(contact.getWork());
			existing.setDescription(contact.getDescription());
			
			Contact updated = contactRepository.save(existing);
			
			System.out.println("Contact saved successfully");
			
			model.addAttribute("message", new Message("Successfully Update The Contact", "alert-success"));
			model.addAttribute("contact", updated);
			
			return "redirect:/contact/"+existing.getcId();
			
		} catch (Exception e) {
			// TODO: handle exception
			model.addAttribute("message", new Message("Something Wrong While Updating the Contact", "alert-danger"));
			model.addAttribute("contact", contact);
			return "redirect:/dashboard/contact-view?error=error";
		}
	}
	
	
	@GetMapping("contact/delete/{id}")
	public String deleteContact(@PathVariable int id, Principal principal, Model model) {
		Contact contact = contactRepository.findById(id).orElse(null);
		
		if (contact == null) {
			return "redirect:/contacts?error=notfound";
		}
		
		contactRepository.delete(contact);
		
		return "redirect:/contacts?success=deleted";
	}
	
	
	@PostMapping("/process-contact")
	public String processContact(@Valid @ModelAttribute Contact contact, BindingResult result, Principal principal, Model model) {
		
		String email = principal.getName();
		User user = userRepository.findByEmail(email);
		model.addAttribute("user", user);
		
		if (result.hasErrors()) {
			model.addAttribute("title", "Add Contact");
			
			return "dashboard/add-contact";
		}
		
		try {
			
			contact.setUser(user);			
			contactRepository.save(contact);
			
			System.out.println("Contact saved successfully");
			
			model.addAttribute("message", new Message("Contact saved successfully!", "alert-success"));
			model.addAttribute("contact", new Contact()); // reset form
			
			return "dashboard/add-contact";
			
		} catch (Exception e) {
			System.out.println("Something went wrong...");
			e.printStackTrace();
			model.addAttribute("message", new Message("Something went wrong!", "alert-danger"));
			model.addAttribute("contact", contact);
			return "dashboard/add-contact";
		}
	}
}
