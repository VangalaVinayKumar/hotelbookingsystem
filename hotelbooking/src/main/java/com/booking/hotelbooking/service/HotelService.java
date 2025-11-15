package com.booking.hotelbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.booking.hotelbooking.entity.Hotel;
import com.booking.hotelbooking.repository.HotelRepository;

@Service
public class HotelService {
	
	@Autowired
	private HotelRepository hotelRepository ;
	
	public Hotel createHotel(Hotel hotel)
	{
		return hotelRepository.save(hotel);
	}
	public List<Hotel> getAllHotels()
	{
		return hotelRepository.findAll();
	}
	
	public Hotel getHotelById(long id)
	{
		return hotelRepository.findById(id).get();
	}
	
	public void deleteHotelById(long id)
	{
		hotelRepository.deleteById(id);
	}	
}
