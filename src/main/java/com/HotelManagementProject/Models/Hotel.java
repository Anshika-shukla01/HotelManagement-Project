package com.HotelManagementProject.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Hotel {
	@Id
	private  String hotelId;
	private String hotelName;
	private String hotelLocation;
	private String hotelRating;
	private String hotelNumber;
	
	public Hotel() {
		super();
	}
	@Override
	public String toString() {
		return "Hotel [hotelId=" + hotelId + ", hotelName=" + hotelName + ", hotelLocation=" + hotelLocation
				+ ", hotelRating=" + hotelRating + ", hotelNumber=" + hotelNumber + ", getHotelId()=" + getHotelId()
				+ ", getHotelName()=" + getHotelName() + ", getHotelLocation()=" + getHotelLocation()
				+ ", getHotelRating()=" + getHotelRating() + ", getHotelNumber()=" + getHotelNumber() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	
	public String getHotelId() {
		return hotelId;
	}
	
	public void setHotelId(String hotelId) {
		this.hotelId = hotelId;
	}
	
	public String getHotelName() {
		return hotelName;
	}
	
	public void setHotelName(String hotelName) {
		this.hotelName = hotelName;
	}
	
	public String getHotelLocation() {
		return hotelLocation;
	}
	
	public void setHotelLocation(String hotelLocation) {
		this.hotelLocation = hotelLocation;
	}
	
	public String getHotelRating() {
		return hotelRating;
	}
	
	public void setHotelRating(String hotelRating) {
		this.hotelRating = hotelRating;
	}
	
	public String getHotelNumber() {
		return hotelNumber;
	}
	
	public void setHotelNumber(String hotelNumber) {
		this.hotelNumber = hotelNumber;
	}
	
	public Hotel(String hotelId, String hotelName, String hotelLocation, String hotelRating, String hotelNumber) {
		super();
		this.hotelId = hotelId;
		this.hotelName = hotelName;
		this.hotelLocation = hotelLocation;
		this.hotelRating = hotelRating;
		this.hotelNumber = hotelNumber;
	}

}
