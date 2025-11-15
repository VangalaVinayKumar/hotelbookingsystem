package com.booking.hotelbooking.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.booking.hotelbooking.entity.Hotel;
@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    // Define custom query methods here, if necessary
}
