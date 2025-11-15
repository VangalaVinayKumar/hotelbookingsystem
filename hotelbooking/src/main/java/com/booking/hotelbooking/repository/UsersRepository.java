package com.booking.hotelbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.booking.hotelbooking.entity.Users;


@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {
    /*Users findByEmail(String email);
    Users findByBooking(Booking booking);*/
}
