package com.TaskManage.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.TaskManage.Entity.UserProfileUpdate;
import com.TaskManage.Repository.UserProfileUpdateRepository;

import io.jsonwebtoken.Claims;

public class UserProfileUpdateService {
	
	@Autowired
	private UserProfileUpdateRepository  userProfileRepo;
	
	public String  updateUserProfile(UserProfileUpdate profile) {
		UserProfileUpdate user=new UserProfileUpdate();
		user.setUserName(profile.getUserName());
		user.setUserOfficialEmail(profile.getUserOfficialEmail());
		user.setOrganizationName(profile.getOrganizationName());
		user.setDepartment(profile.getDepartment());
		user.setDesignation(profile.getDesignation());
		user.setActive(true);
		
		 userProfileRepo.save(user);
		 
		 return "Update User profile";
		 
	}
	
	public List<UserProfileUpdate>getAllProfile(){
		return userProfileRepo.findAll().stream().collect(Collectors.toList());
	}
	
	public UserProfileUpdate getProfileByEmail(String userOfficialEmail) {
		UserProfileUpdate user=userProfileRepo.findByUserOfficialEmail(userOfficialEmail).orElseThrow(()->new RuntimeException("user not found"));
		return user;
	}
	
	
	
	}


