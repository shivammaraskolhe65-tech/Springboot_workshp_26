package com.complaintbox.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.complaintbox.entity.UserMaster;
import com.complaintbox.service.UserService;

@CrossOrigin( origins = "http://localhost:5173")
@RestController
@RequestMapping("/user")
public class APIController {

	@Autowired
	UserService userService;
	
	
	// API 
	// Data Insert 
	@PostMapping("/saveUser")
	public ResponseEntity<?> saveUser(@RequestBody UserMaster user)
	{
		try
		{
		 
			 userService.saveDataService(user);
			 return  ResponseEntity.ok("User Data Save Successfully");
		 
		}
		catch (Exception e) {
			 return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
			 			.body("Error in User Data");
		}
	}
	
	
	// Get User Data By ID
	
	@GetMapping("/getUser")
	public  ResponseEntity<UserMaster> getUserData()
	{
		 return userService.getUserService(id);
	}
	
	

	
	// Get All Users
    @GetMapping("/all")
    public List<UserMaster> getAllUsers() {
        return userService.getAllUsers();
    }
	
	
	
	
	
	
	
}
