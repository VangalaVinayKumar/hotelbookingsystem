package com.booking.hotelbooking.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.booking.hotelbooking.entity.Hotel;
import com.booking.hotelbooking.service.HotelService;

@CrossOrigin(origins ="*")
@RestController
@RequestMapping("/hotelbooking/hotels")
public class HotelController {
	
	@Autowired
	private HotelService hotelService;

	public HotelController(HotelService hotelService) {
		super();
		this.hotelService = hotelService;
	}
	
	@PostMapping("/addHotel")
	public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel)
	{
		return new ResponseEntity<Hotel>(hotelService.createHotel(hotel),HttpStatus.CREATED);
	}
	
	
	@GetMapping("/all")
	public List<Hotel> getAllHotels()
	{
		return hotelService.getAllHotels();
	}
	
	@GetMapping("/{hotel_id}")
	public ResponseEntity<Hotel> getHotelById(@PathVariable("hotel_id") long hotel_id)
	{
		return new ResponseEntity<Hotel>(hotelService.getHotelById(hotel_id),HttpStatus.OK);
	}
	
	@DeleteMapping("/{hotel_id}")
	public ResponseEntity<String> deleteHotelById(@PathVariable("hotel_id") long hotel_id)
	{
		hotelService.deleteHotelById(hotel_id);
		return new ResponseEntity<String>("Deleted Successfully",HttpStatus.OK);
	}
	
	
}