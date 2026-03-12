package com.klu.fsad.exam.service;

import com.klu.fsad.exam.model.Booking;

public interface BookingService {

    public Booking addBooking(Booking booking);
    public void deleteBooking(int id);
}
