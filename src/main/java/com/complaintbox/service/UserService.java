package com.complaintbox.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.complaintbox.entity.UserMaster;
import com.complaintbox.repository.UserRepo;
// Logic
@Service
public class UserService {

	@Autowired
	UserRepo userRepo;
	
	// Get All Users
    public List<UserMaster> getAllUsers() {
        return userRepo.findAll();
    }
	
	public void saveDataService(UserMaster user)
	{
		userRepo.save(user);
		
	}
	
	public ResponseEntity<UserMaster> getUserService(int id)
	{
	  
	   return userRepo.findById(id)
			   .map(ResponseEntity::ok)
			   .orElse(ResponseEntity.notFound().build());

	   
	}
	
	
	
}
