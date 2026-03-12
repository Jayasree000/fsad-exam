package com.klu.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.fsad.exam.model.Booking;

public interface BookingRepository extends JpaRepository<Booking,Integer>
{

}
