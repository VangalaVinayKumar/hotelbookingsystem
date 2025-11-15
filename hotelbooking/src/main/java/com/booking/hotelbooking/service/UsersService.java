package com.booking.hotelbooking.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.booking.hotelbooking.entity.Booking;
import com.booking.hotelbooking.entity.Users;
import com.booking.hotelbooking.repository.UsersRepository;

@Service
public class UsersService {
	
	@Autowired
	private UsersRepository usersRepository;
	
	public Users registerUser(Users users)
	{
		return usersRepository.save(users);
	}
	
	public List<Users> getAllUsers()
	{
		return usersRepository.findAll();
	}
	
	
	public Users getUserById(long id)
	{
		return usersRepository.findById(id).get();
	}
	
	public List<Users> findAllByRole(String role)
	{
		List<Users> users=new ArrayList<Users>();
		
		for(Users user : usersRepository.findAll())
		{
			if(user.getUserRole().equals(role))
			{
				users.add(user);
			}
		}
		
		return users;
	}
	
	public Users findByUserName(String username)
	{
		Users u=null;
		
		for(Users user:getAllUsers())
		{
			if(user.getName().toLowerCase().equals(username.toLowerCase()))
			{
				u=user;
				break;
			}
		}
		
		return u;
	}
	
	public Booking getBookingsByUsers(long id) {
      Users user = getUserById(id);
      return user.getBooking();
  }
	/*
	public void deleteUserById(long id)
	{
		usersRepository.deleteById(id);
	}	
	*/
}
