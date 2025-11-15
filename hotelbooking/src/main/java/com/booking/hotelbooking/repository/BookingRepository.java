package com.booking.hotelbooking.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.booking.hotelbooking.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {
    
	//List<Booking> findByUserId(String userId);
    //List<Booking> findByRoomId(String roomId);
	
}
