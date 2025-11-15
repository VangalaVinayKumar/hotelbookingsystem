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
public class Room {
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	@Column(name ="room_id")
	private long id ;
	
	@Column(name ="type_of")
	private String type ;
	
	@Column(name ="price_per_night")
	private int pricePerNight ;
	
	@Column(name="is_Available")
	private String isAvailable ;
	
	@ManyToOne
	@JsonIgnore
	@JoinColumn(name="hotel_id")
	private Hotel hotel ;
	
	@OneToOne(mappedBy="room")
	@JsonIgnore
	private Booking booking ;

	public Room() {
		super();
	}

	public Room(long id, String type, int pricePerNight, String isAvailable, Hotel hotel) {
		super();
		this.id = id;
		this.type = type;
		this.pricePerNight = pricePerNight;
		this.isAvailable = isAvailable;
		this.hotel = hotel;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getPricePerNight() {
		return pricePerNight;
	}

	public void setPricePerNight(int pricePerNight) {
		this.pricePerNight = pricePerNight;
	}

	public String isAvailable() {
		return isAvailable;
	}

	public void setAvailable(String isAvailable) {
		this.isAvailable = isAvailable;
	}

	public Hotel getHotel() {
		return hotel;
	}

	public void setHotel(Hotel hotel) {
		this.hotel = hotel;
	}

	public Booking getBooking() {
		return booking;
	}

	public void setBooking(Booking booking) {
		this.booking = booking;
	}

	@Override
	public String toString() {
		return "Room [id=" + id + ", type=" + type + ", pricePerNight=" + pricePerNight + ", isAvailable=" + isAvailable
				+ ", hotel=" + hotel + "]";
	}

	
	
	
		
	
}
