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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.booking.hotelbooking.entity.Booking;
import com.booking.hotelbooking.service.BookingService;

@CrossOrigin(origins ="*")
@RestController
@RequestMapping("/hotelbooking/bookings")
public class BookingController {
	
	@Autowired
	private BookingService bookingService ;
	
	
	
	public BookingController(BookingService bookingService) {
		super();
		this.bookingService = bookingService;
	}



	@PostMapping("/addBooking")
	public ResponseEntity<Booking> saveBooking(@RequestBody Booking booking)
	{
		return new ResponseEntity<Booking>(bookingService.saveBooking(booking),HttpStatus.CREATED);
	}
	
	@GetMapping("/all")
	public List<Booking> getAllBookings()
	{
		return bookingService.getAllBookings();
	}
	
	@GetMapping("/{booking_id}")
	public ResponseEntity<Booking> getBookingByBookingId(@PathVariable("booking_id") long booking_id)
	{
		return new ResponseEntity<Booking>(bookingService.getBookingByBookingId(booking_id),HttpStatus.OK);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Booking> updateBookingStatus(@PathVariable("id") long id, @RequestBody Booking booking)
	{
		return new ResponseEntity<Booking>(bookingService.updateBookingStatus(booking,id),HttpStatus.OK);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteBookingById(@PathVariable("id") long id)
	{
		bookingService.deleteBookingById(id);
		return new ResponseEntity<String>("Deleted Successfully",HttpStatus.OK);
	}
	/*@GetMapping("/hai-{name}")
	public String hehe(@PathVariable("name") String name)
	{
		return "hello "+ name;
	}
	*/
	

}