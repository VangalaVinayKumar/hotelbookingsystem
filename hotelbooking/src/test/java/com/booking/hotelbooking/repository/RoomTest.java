package com.booking.hotelbooking.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.booking.hotelbooking.entity.Hotel;
import com.booking.hotelbooking.entity.Room;
import com.booking.hotelbooking.repository.RoomRepository;
import com.booking.hotelbooking.service.RoomService;

@SpringBootTest
public class RoomTest {
	
	@Autowired
	private RoomService roomService ;
	
	@Autowired
	private RoomRepository roomRepository ;
	
	@Test
	void testRoomById()
	{
		long id = 1 ;
		Room room = new Room();
		room.setId(123);
		room.setType("Ac");
		room.setPricePerNight(2000);
		room.setAvailable("false");
		Room result = roomRepository.findById(id).get();
		assertNotEquals(room,result);
	}
	
	@Test
	void testcreateRoom()
	{
		Room room = new Room();
		long hotelId =501 ;
		room.setId(1);
		room.setType("Ac");
		room.setPricePerNight(2000);
		room.setAvailable("false");
		
		roomService.createRoom(room,hotelId);
		
		Room savedRoom = roomRepository.findById(room.getId()).orElse(null);
		assertEquals("Ac",savedRoom.getType());
	}
}
