package com.booking.hotelbooking.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Booking {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name ="booking_id")
	private long bookingId ;
	
	@Column(name ="check_in")
	private String checkIn ;
	
	@Column(name ="check_out")
	private String checkOut ;
	
	@Column(name ="total_price")
	private int totalPrice ;
	
	@Column(name ="status")
	private String status ;
	
	
	@OneToOne
	
	@JoinColumn(name= "user_id")
	private Users users ;
	
	@OneToOne
	
	@JoinColumn(name="room_id")
	private Room room ;
	
	@ManyToOne
	
	@JoinColumn(name="hotel_id")
	private Hotel hotel ;
	
	
	public Booking() {
		super();
	}

	public Booking(int bookingId, String checkIn, String checkOut, int totalPrice, String status, Users users,
			Room room, Hotel hotel) {
		super();
		this.bookingId = bookingId;
		this.checkIn = checkIn;
		this.checkOut = checkOut;
		this.totalPrice = totalPrice;
		this.status = status;
		this.users = users;
		this.room = room;
		this.hotel = hotel;
	}

	public long getBookingId() {
		return bookingId;
	}

	public void setBookingId(long bookingId) {
		this.bookingId = bookingId;
	}

	public String getCheckIn() {
		return checkIn;
	}

	public void setCheckIn(String checkIn) {
		this.checkIn = checkIn;
	}

	public String getCheckOut() {
		return checkOut;
	}

	public void setCheckOut(String checkOut) {
		this.checkOut = checkOut;
	}

	public int getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Users getUsers() {
		return users;
	}

	public void setUsers(Users users) {
		this.users = users;
	}

	public Room getRoom() {
		return room;
	}

	public void setRoom(Room room) {
		this.room = room;
	}

	public Hotel getHotel() {
		return hotel;
	}

	public void setHotel(Hotel hotel) {
		this.hotel = hotel;
	}

	@Override
	public String toString() {
		return "Booking [bookingId=" + bookingId + ", checkIn=" + checkIn + ", checkOut=" + checkOut + ", totalPrice="
				+ totalPrice + ", status=" + status + ", users=" + users + ", room=" + room + ", hotel=" + hotel + "]";
	}
	
	
	
}
