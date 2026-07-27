package com.complaintbox.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
public class UserMaster
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	
	String name;
	String mobileno;
	
	String branch;
	String email;
	String password;
	
	
	
	public UserMaster(int id, String name, String mobileno, String branch, String email, String password) {
		super();
		this.id = id;
		this.name = name;
		this.mobileno = mobileno;
		this.branch = branch;
		this.email = email;
		this.password = password;
	}

  
	
	
	

	public int getId() {
		return id;
	}






	public void setId(int id) {
		this.id = id;
	}






	public String getName() {
		return name;
	}






	public void setName(String name) {
		this.name = name;
	}






	public String getMobileno() {
		return mobileno;
	}






	public void setMobileno(String mobileno) {
		this.mobileno = mobileno;
	}






	public String getBranch() {
		return branch;
	}






	public void setBranch(String branch) {
		this.branch = branch;
	}






	public String getEmail() {
		return email;
	}






	public void setEmail(String email) {
		this.email = email;
	}






	public String getPassword() {
		return password;
	}






	public void setPassword(String password) {
		this.password = password;
	}






	public UserMaster() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
