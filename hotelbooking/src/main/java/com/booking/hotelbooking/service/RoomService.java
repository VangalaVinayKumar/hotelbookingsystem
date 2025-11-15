package com.booking.hotelbooking.service;

import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.booking.hotelbooking.entity.Hotel;
import com.booking.hotelbooking.entity.Room;
import com.booking.hotelbooking.repository.RoomRepository;
import com.booking.hotelbooking.repository.HotelRepository;


@Service
public class RoomService {

	@Autowired
	private RoomRepository roomRepository ;
	
	@Autowired
	private HotelRepository hotelRepository ;
	
	public Room createRoom(Room room,long hotelId)
	{
//		Room rooms = roomRepository.findById(roomId).get();
		Hotel hotel =hotelRepository.findById(hotelId).get();
		
		room.setHotel(hotel);
		return roomRepository.save(room);
	}
	public List<Room> getAllRooms()
	{
		return roomRepository.findAll();
	}
	
	public Room getRoomById(long id)
	{
		return roomRepository.findById(id).get();
	}
	
	public List<Room> getRoomByType(String type)
	{
		List<Room> rooms=new ArrayList<Room>();
				
				for(Room room: roomRepository.findAll())
				{
					if(room.getType().equals(type))
					{
						rooms.add(room);
					}
				}
		return rooms;
	}
	
	public void deleteRoomById(long id)
	{
		roomRepository.deleteById(id);
	}	
}
