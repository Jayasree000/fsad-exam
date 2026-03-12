package com.klu.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klu.fsad.exam.service.BookingService;
import com.klu.fsad.exam.model.Booking;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    BookingService service;

    @PostMapping("/add")
    public Booking addBooking(@RequestBody Booking booking) {
        return service.addBooking(booking);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteBooking(@PathVariable int id) {
        service.deleteBooking(id);
        return "Booking Deleted";
    }
}