package com.HotelManagementProject.Services;

import java.util.List;

import javax.management.relation.RoleInfoNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HotelManagementProject.Models.User;
import com.HotelManagementProject.Repo.UserRepo;
import com.HotelManagementProject.exceptions.ResourseNotFoundException;

@Service
public class UserService {
	
	@Autowired
	private  UserRepo repo;
	
	public static int id=100;

	public User createUser(User u) {
		u.setUserId(id++ + "");
		repo.save(u);
		return u;
	}
	
	public int createUsetInBatch(List<User> u) {
		for(User user:u)user.setUserId(id++ + "");
		repo.saveAll(u);
		return u.size();
	}
	
	public User getUserDetails(String id) {
		return repo.findById(id).orElseThrow(() -> new ResourseNotFoundException("with  this user id user not found" + id));
	}
	
	public List<User> getUserDetailsInBatch() {
		return repo.findAll();
	}
	
	public void updateUser(String id, User u) {
		User user = repo.findById(id).orElseThrow(() -> new ResourseNotFoundException("user not found " + id));
		user.setUserName(u.getUserName());
		repo.save(user);
	}

	public void deleteUser(String id) {
		User user = repo.findById(id).
				orElseThrow(() -> new ResourseNotFoundException("with this userid user not found" + id));
		repo.delete(user);
	}

}
