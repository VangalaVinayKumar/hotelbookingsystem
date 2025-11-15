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

import com.booking.hotelbooking.entity.Booking;
import com.booking.hotelbooking.entity.Users;
import com.booking.hotelbooking.service.UsersService;

@CrossOrigin(origins ="*")
@RestController
@RequestMapping("/hotelbooking/users")
public class UsersController {
	
	@Autowired
	private UsersService usersService;

	public UsersController(UsersService usersService) {
		super();
		this.usersService = usersService;
	}
	
	@PostMapping("/addUser")
	public ResponseEntity<Users> registerUser(@RequestBody Users users)
	{
		return new ResponseEntity<Users>(usersService.registerUser(users),HttpStatus.CREATED);
	}
	
	@GetMapping("/all")
	public List<Users> getAllUsers()
	{
		return usersService.getAllUsers();
	}
	
	@GetMapping("/{user_id}")
	public ResponseEntity<Users> getUserById(@PathVariable("user_id") long user_id)
	{
		return new ResponseEntity<Users>(usersService.getUserById(user_id),HttpStatus.OK);
	}
	
	@GetMapping("/role/{user_role}")
	public List<Users> findAllByRole(@PathVariable("user_role") String user_role)
	{
		return usersService.findAllByRole(user_role);
	}
	
	@GetMapping("/username/{user_name}")
	public ResponseEntity<Users> findByUserName(@PathVariable("user_name") String user_name)
	{
		return new ResponseEntity<Users>(usersService.findByUserName(user_name),HttpStatus.OK);
	}
	
	 @GetMapping("/{id}/bookings")
	 public Booking getBookingsByUsers(@PathVariable Long id) {
       return usersService.getBookingsByUsers(id);
	 }
	/*
	@DeleteMapping("/deleteuser/{user_id}")
	public ResponseEntity<String> deleteUserById(@PathVariable("user_id") long user_id)
	{
		usersService.deleteUserById(user_id);
		return new ResponseEntity<String>("Deleted Successfully",HttpStatus.OK);
	}
	*/
	
}
