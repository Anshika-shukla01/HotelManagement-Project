package com.HotelManagementProject.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.HotelManagementProject.Models.User;

@Repository
public interface UserRepo extends JpaRepository <User, String>{

}
