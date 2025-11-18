package com.HotelManagementProject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.HotelManagementProject.Models.User;
import com.HotelManagementProject.Services.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@PostMapping
	public User createUser(@RequestBody User u) {
		System.out.println(u);
		System.out.println("+++++++++++++++++++++++++++++++++++++++++++ step1");
		
		return userService.createUser(u);
	}
	
	@GetMapping("/{id}")
	public User getUser(@PathVariable String id) {
		return userService.getUserDetails(id);
	}
	
	@GetMapping
	public List<User> getuserInBatch(){
		return userService.getUserDetailsInBatch();
	}
	
	
	@PostMapping("/all")
	public int createUserInBatch(@RequestBody List<User> u) {
		System.out.println(u);
		System.out.println("+++++++++++++++++++++++++++++ step2");
		return userService.createUsetInBatch(u);
	}
	
	@DeleteMapping("/{id}")
	public void deleteUser(@PathVariable String id) {
		userService.deleteUser(id);
	}

}
