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

import com.booking.hotelbooking.entity.Room;
import com.booking.hotelbooking.service.RoomService;
@CrossOrigin(origins ="*")
@RestController
@RequestMapping("/hotelbooking/rooms")
public class RoomController {
	
	@Autowired
	private RoomService roomService;
	
	
	public RoomController(RoomService roomService) {
		super();
		this.roomService = roomService;
	}


	@PostMapping("/addRoom/{hotel_id}")
	public ResponseEntity<Room> createRoom(@RequestBody Room room,@PathVariable long hotel_id)
	{
		return new ResponseEntity<Room>(roomService.createRoom(room,hotel_id),HttpStatus.CREATED);
	}
	
	@GetMapping("/all")
	public List<Room> getAllRooms()
	{
		return roomService.getAllRooms();
	}
	
	@GetMapping("/{room_id}")
	public ResponseEntity<Room> getRoomById(@PathVariable("room_id") long room_id)
	{
		return new ResponseEntity<Room>(roomService.getRoomById(room_id),HttpStatus.OK);
	}
	
	@GetMapping("/type/{room_type}")
	public List<Room> getRoomByType(@PathVariable("room_type") String room_type)
	{
		return roomService.getRoomByType(room_type);
	}
	
	/*
	@DeleteMapping("/deleteRoom/{room_id}")
	public ResponseEntity<String> deleteRoomById(@PathVariable("room_id") long room_id)
	{
		roomService.deleteRoomById(room_id);
		return new ResponseEntity<String>("Deleted Successfully",HttpStatus.OK);
	}
	*/
}
