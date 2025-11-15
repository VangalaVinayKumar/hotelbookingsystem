package com.booking.hotelbooking.repository;
import com.booking.hotelbooking.entity.Hotel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.booking.hotelbooking.entity.Users ;
import com.booking.hotelbooking.service.HotelService;
import com.booking.hotelbooking.service.UsersService;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

@SpringBootTest
public class HotelTest {
	
	@Autowired
	private HotelService hotelService ;
	
	@Autowired
	private HotelRepository hotelRepository ;
	
	@Test
	void testHotelById()
	{
		long hotelId = 501 ;
		Hotel hotel = new Hotel();
		hotel.setHotelId(1234);
		hotel.setName("radisson");
		hotel.setEmailId("radisson@gmail.com");
		hotel.setPhoneNumber("98877665");
		hotel.setLocation("hyd");
		hotel.setManager("ram"); 
		
		Hotel result = hotelRepository.findById(hotelId).get();
		assertNotEquals(hotel,result);
		
	}
	
	@Test
	void testRegisterUser()
	{
		Hotel hotel = new Hotel();
		hotel.setHotelId(501);
		hotel.setName("radisson");
		hotel.setEmailId("radisson@gmail.com");
		hotel.setPhoneNumber("98877665");
		hotel.setLocation("hyd");
		hotel.setManager("ram"); 
		
		hotelService.createHotel(hotel);
		
		Hotel savedHotel = hotelRepository.findById(hotel.getHotelId()).orElse(null);
		
		
		assertEquals("radisson",savedHotel.getName());
		assertNotEquals("Avenue@gmail.com",savedHotel.getEmailId());
		
	}
	
	
	
}
