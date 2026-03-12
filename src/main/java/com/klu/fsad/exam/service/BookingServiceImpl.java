package com.klu.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klu.fsad.exam.repository.BookingRepository;
import com.klu.fsad.exam.model.Booking;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    BookingRepository repo;

    public Booking addBooking(Booking booking) {
        return repo.save(booking);
    }

    public void deleteBooking(int id) {
        repo.deleteById(id);
    }
}
