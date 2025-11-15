package com.booking.hotelbooking.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

import java.util.*;

@Entity
public class Users {
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	@Column(name ="user_id")
	private long userId ;

	@Column(name ="name")
	private String name ;
	
	@Column(name ="email_id")
	private String emailId ;
	
	@Column(name ="contact")
	private String contact ;
	
	@Column(name ="password")
	private String password ;
	
	@Column(name ="user_role")
	private String userRole ;
	
	@OneToOne(mappedBy="users")
	@JsonIgnore
	private Booking booking;

	

	public Users() {
		super();
	}

	public Users(long userId, String name, String emailId, String contact, String password, String userRole) {
		super();
		this.userId = userId;
		this.name = name;
		this.emailId = emailId;
		this.contact = contact;
		this.password = password;
		this.userRole = userRole;
		
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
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

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUserRole() {
		return userRole;
	}

	public void setUserRole(String userRole) {
		this.userRole = userRole;
	}

	
	

	public Booking getBooking() {
		return booking;
	}

	public void setBooking(Booking booking) {
		this.booking = booking;
	}

	@Override
	public String toString() {
		return "Users [userId=" + userId + ", name=" + name + ", emailId=" + emailId + ", contact=" + contact
				+ ", password=" + password + ", userRole=" + userRole + ", booking=" + booking + "]";
	}

	
	
	

}
