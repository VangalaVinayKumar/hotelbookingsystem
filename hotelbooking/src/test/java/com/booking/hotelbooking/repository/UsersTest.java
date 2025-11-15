package com.booking.hotelbooking.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.booking.hotelbooking.entity.Users;
import com.booking.hotelbooking.service.UsersService;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

@SpringBootTest
public class UsersTest {
	
	@Autowired
	private UsersService usersService ;
	
	@Autowired
	private UsersRepository usersRepository ;
	
	@Test
	void testUsersById()
	{
		long usersId = 101 ;
		Users users = new Users(1234,"Vinay","vinay@gmail.com","8074955","abc123","customer"); 
		users.setUserId(usersId);
		
		Users result = usersRepository.findById(usersId).get();
		assertNotEquals(users,result);
		
	}
	
	@Test
	void testRegisterUser()
	{
		Users users = new Users(101,"user","user@gmail.com","9988998989","password","role");
		
		usersService.registerUser(users);
		
		Users savedUsers = usersRepository.findById(users.getUserId()).orElse(null);
		
		
		assertEquals("user",savedUsers.getName());
		assertEquals("user@gmail.com",savedUsers.getEmailId());
		
		
	}
	
	
	
}
