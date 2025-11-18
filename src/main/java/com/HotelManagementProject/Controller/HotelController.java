package com.HotelManagementProject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.HotelManagementProject.Models.Hotel;
import com.HotelManagementProject.Services.HotelService;

@RestController
@RequestMapping("/hotels")
public class HotelController {
	
	@Autowired
	HotelService hotelService;
	
	@PostMapping
	public Hotel createHotel(@RequestBody Hotel h) {
		
		System.out.println(h);
		return hotelService.createHotel(h);
	}
	
	@GetMapping("/{id}")
	public Hotel getHotel(@PathVariable String id) {
//		System.out.println(h);
		return hotelService.getHotelDetails(id);
	}
	
	@GetMapping
	public List<Hotel> getHotelInBatch() {
//		System.out.println(h);
		return hotelService.getHotelDetailsInBatch();
		}
	
	@PostMapping("/all")
	public int createHotelInBatch(@RequestBody List<Hotel> h) {
		System.out.println(h);
		return hotelService.creatHotelInBatch(h);	
	}
	
	public List<Hotel> addHotels(@RequestBody List<Hotel> hotels) {
		return hotelService.addHotels(hotels);
	}
	
	@DeleteMapping("/{id}")
	public void deleteHotel(@PathVariable String id) {
//		System.out.println(h);
		hotelService.deleteHotel(id);
	}
	
	@PutMapping("/{id}")
	public void updateHotel(@PathVariable String id, @RequestBody Hotel h) {
		System.out.println(h);
		hotelService.updateHotel(id, h);
	}

}
