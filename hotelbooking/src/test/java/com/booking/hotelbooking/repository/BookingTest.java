package com.booking.hotelbooking.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.booking.hotelbooking.repository.BookingRepository;
import com.booking.hotelbooking.service.BookingService;
import com.booking.hotelbooking.entity.Booking;

@SpringBootTest
public class BookingTest {
	@Autowired
	private BookingService bookingService ;
	
	@Autowired
	private BookingRepository bookingRepository ;
	
	@Test
	void testHotelById()
	{
		long bookingId = 301 ;
		Booking booking = new Booking();
		booking.setBookingId(1234);
		booking.setCheckIn("23-09-23");
		booking.setCheckOut("24-09-23");
		
		
		Booking result = bookingRepository.findById(bookingId).get();
		assertNotEquals(booking,result);
		
	}
	
	@Test
	void testSaveBooking()
	{
		Booking booking = new Booking();
		long bookingId = 301 ;
		booking.setBookingId(301);
		booking.setCheckIn("23-09-23");
		booking.setCheckOut("24-09-23");
		
		bookingService.saveBooking(booking);
		
		Booking savedBooking = bookingRepository.findById(booking.getBookingId()).orElse(null);
		assertEquals("23-09-23",savedBooking.getCheckIn());
		assertNotEquals("25-09-23",savedBooking.getCheckOut());
	}
}
