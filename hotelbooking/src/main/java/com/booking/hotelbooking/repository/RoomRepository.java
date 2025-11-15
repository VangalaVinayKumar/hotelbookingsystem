package com.booking.hotelbooking.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.booking.hotelbooking.entity.Room;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    //List<Room> findByHotelIdAndIsAvailableTrue(String hotelId);
    
    //List<Room> findByType(String type);
}
