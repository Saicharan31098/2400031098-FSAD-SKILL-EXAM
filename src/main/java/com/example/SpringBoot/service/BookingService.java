package com.example.SpringBoot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringBoot.model.BookingModel;
import com.example.SpringBoot.repository.BookingRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    // Add Booking
    public BookingModel addBooking(BookingModel booking) {
        return bookingRepository.save(booking);
    }

    // Delete Booking
    public String deleteBooking(int id) {
        bookingRepository.deleteById(id);
        return "Booking Deleted Successfully";
    }
}