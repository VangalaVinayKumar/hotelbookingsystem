package com.booking.hotelbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.booking.hotelbooking.entity.Booking;
import com.booking.hotelbooking.entity.Hotel;
import com.booking.hotelbooking.entity.Room;
import com.booking.hotelbooking.entity.Users;
import com.booking.hotelbooking.exception.InvalidValueException;
import com.booking.hotelbooking.repository.BookingRepository;
import com.booking.hotelbooking.repository.HotelRepository;
import com.booking.hotelbooking.repository.RoomRepository;
import com.booking.hotelbooking.repository.UsersRepository;

@Service
public class BookingService {
	
	@Autowired
	private BookingRepository bookingRepository ;
	
	@Autowired
	private RoomRepository roomRepository;
	
	@Autowired
	private HotelRepository hotelRepository;
	
	@Autowired
	private UsersRepository usersRepository ;
	
	public Booking saveBooking(Booking booking)
	{
//		Users user = usersRepository.findById(userId).get();
//		Hotel hotel = hotelRepository.findById(hotelId).get();
//		Room room = roomRepository.findById(roomId).get();
		
		
//		booking.setUsers(booking.users);
//		booking.setHotel(booking.hotel);
//		booking.setRoom(booking.room);
		
		return bookingRepository.save(booking);
	}
	public List<Booking> getAllBookings()
	{
		return bookingRepository.findAll();
	}
	
	public Booking getBookingByBookingId(long id)
	{
		return bookingRepository.findById(id).orElseThrow(()-> new InvalidValueException("Not Exist"));
	}
	
	public Booking updateBookingStatus(Booking booking,long booking_id)
	{
		Booking existingBooking = bookingRepository.findById(booking_id).get();
		
		existingBooking.setCheckIn(booking.getCheckIn());
		existingBooking.setCheckOut(booking.getCheckOut());
		existingBooking.setTotalPrice(booking.getTotalPrice());
		existingBooking.setStatus(booking.getStatus());
		bookingRepository.save(existingBooking);
		return existingBooking;
	}
	
	public void deleteBookingById(long id)
	{
		bookingRepository.findById(id).orElseThrow(()-> new InvalidValueException("Not Exist"));
		bookingRepository.deleteById(id);
	}	
	
}
