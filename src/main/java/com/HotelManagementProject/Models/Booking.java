package com.HotelManagementProject.Models;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // should be Long or int, not String

    @ManyToOne
    private User user;  // ✅ this is the field that 'mappedBy = "user"' refers to

    @ManyToOne
    private Hotel hoteldetail; // ✅ properly mapped relation

    private LocalDate checkInData;
    private LocalDate checkOutData;
    private String status;

    public Booking() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Hotel getHoteldetail() { return hoteldetail; }
    public void setHoteldetail(Hotel hoteldetail) { this.hoteldetail = hoteldetail; }

    public LocalDate getCheckInData() { return checkInData; }
    public void setCheckInData(LocalDate checkInData) { this.checkInData = checkInData; }

    public LocalDate getCheckOutData() { return checkOutData; }
    public void setCheckOutData(LocalDate checkOutData) { this.checkOutData = checkOutData; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Booking [id=" + id + ", user=" + user + ", hoteldetail=" + hoteldetail +
                ", checkInData=" + checkInData + ", checkOutData=" + checkOutData +
                ", status=" + status + "]";
    }
}
