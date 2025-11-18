package com.HotelManagementProject.Services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HotelManagementProject.Models.Hotel;
import com.HotelManagementProject.Repo.HotelRepo;
import com.HotelManagementProject.exceptions.ResourseNotFoundException;

@Service
public class HotelService {
	
	@Autowired
	private HotelRepo repo;
	
	private static int id=1000;
	
	public Hotel createHotel(Hotel h) {
		h.setHotelId(id++ + ":" + h.getHotelName());
		repo.save(h);
		return h;
	}
	public int creatHotelInBatch(List<Hotel> h) {
		for(Hotel hotel : h) 
			hotel.setHotelId(id++ + "");
			repo.saveAll(h);
			return h.size();
		
	}
	public Hotel getHotelDetails(String id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElseThrow(() -> new ResourseNotFoundException("With this hotelId user not found"));
	}
	
	public List<Hotel> getHotelDetailsInBatch() {
		return repo.findAll();
	}
	
	public void deleteHotel(String id) {
		Hotel hotel= repo.findById(id).
				orElseThrow(() -> new ResourseNotFoundException("With this hotelid user not found=" + id));
		repo.delete(hotel);
	}
	
	public void updateHotel(String id, Hotel h) {
		Hotel hotel= repo.findById(id).orElseThrow(() -> new ResourseNotFoundException("With this hotelId user not found=" + id));
		hotel.setHotelRating(h.getHotelRating());
		repo.save(hotel);
	}
	public List<Hotel> addHotels(List<Hotel> hotels) {
		// TODO Auto-generated method stub
		return repo.saveAll(hotels);
	}

}
