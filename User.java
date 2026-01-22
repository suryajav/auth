package com.autho.autho.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "users")


public class User {
	
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(unique = true)
	
	private Long Id;

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	private String username;
	
	private String password;
	
	private String role;// admin role , ROLE USER

	public User orElseThrow(Object object) {
		// TODO Auto-generated method stub
		return null;
	}

	public User orElseThrow1(Object object) {
		// TODO Auto-generated method stub
		return null;
	}

	public User orElseThrow11(Object object) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	

}
