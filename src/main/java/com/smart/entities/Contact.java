package com.smart.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class Contact {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int cId;
	@NotBlank(message = "Name is required")
	@Size(min = 3, max = 29, message = "Name should be minimum 3 digit and maximum 29 degits")
	@Pattern(regexp = "^[a-zA-Z ]+$", message = "Name should contain letter and space only")
	private String name;
	@NotBlank(message = "Nice name is required")
	@Size(min = 3, max = 29, message = "Nice name should be minimum 3 digit and maximum 29 degits")
	@Pattern(regexp = "^[a-zA-Z ]+$", message = "Nick name should contain letter and space only")
	private String nickName;
	@NotBlank(message = "Please enter phone number")
	@Size(min = 9, max = 11)
	private String phone;
	@NotBlank(message = "Email is required")
	@Email(message = "Enter a valid email adress")
	private String email;
	
	@Size(max = 100)
	private String work;
	private String image;
	
	@Size(max = 500, message = "Description can be upto 500 characters")
	private String description;
	
	@ManyToOne()
	private User user;
	
	public int getcId() {
		return cId;
	}
	public void setcId(int cId) {
		this.cId = cId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getNickName() {
		return nickName;
	}
	public void setNickName(String nickName) {
		this.nickName = nickName;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getWork() {
		return work;
	}
	public void setWork(String work) {
		this.work = work;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	
	
}
