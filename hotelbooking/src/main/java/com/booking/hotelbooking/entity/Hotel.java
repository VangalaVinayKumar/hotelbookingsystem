package com.booking.hotelbooking.entity;

import java.util.* ;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Hotel {

	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	@Column(name ="hotel_id")
	private long hotelId ;
	
	@Column(name ="name")
	private String name ;
	
	@Column(name ="email_id")
	private String emailId ;
	
	@Column(name ="phone_number")
	private String phoneNumber ;

	@Column(name ="location_name")
	private String location ;
	
	@Column(name ="hotel_manager")
	private String manager ;
	
	@OneToMany(mappedBy ="hotel")
	@JsonIgnore
	private List<Room> roomList =new ArrayList<>();
	
	@OneToMany(mappedBy ="hotel")
	@JsonIgnore
	private List<Booking> bookingList = new ArrayList<>();


	

	public Hotel() {
		super();
	}


	public Hotel(long hotelId, String name, String emailId, String phoneNumber, String location, String manager,
			List<Room> roomList, List<Booking> bookingList) {
		super();
		this.hotelId = hotelId;
		this.name = name;
		this.emailId = emailId;
		this.phoneNumber = phoneNumber;
		this.location = location;
		this.manager = manager;
		this.roomList = roomList;
		this.bookingList = bookingList;
	}


	public long getHotelId() {
		return hotelId;
	}


	public void setHotelId(long hotelId) {
		this.hotelId = hotelId;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmailId() {
		return emailId;
	}


	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}


	public String getPhoneNumber() {
		return phoneNumber;
	}


	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public String getManager() {
		return manager;
	}


	public void setManager(String manager) {
		this.manager = manager;
	}


	


	public List<Room> getRoomList() {
		return roomList;
	}


	public void setRoomList(List<Room> roomList) {
		this.roomList = roomList;
	}


	public List<Booking> getBookingList() {
		return bookingList;
	}


	public void setBookingList(List<Booking> bookingList) {
		this.bookingList = bookingList;
	}


	@Override
	public String toString() {
		return "Hotel [hotelId=" + hotelId + ", name=" + name + ", emailId=" + emailId + ", phoneNumber=" + phoneNumber
				+ ", location=" + location + ", manager=" + manager + ", roomList=" + roomList + ", bookingList="
				+ bookingList + "]";
	}


	
	
}
