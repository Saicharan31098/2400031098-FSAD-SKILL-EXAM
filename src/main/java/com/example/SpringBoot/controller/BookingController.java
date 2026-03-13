package com.example.SpringBoot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.SpringBoot.model.BookingModel;
import com.example.SpringBoot.repository.BookingRepository;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    // POST API
    @PostMapping("/add")
    public BookingModel addBooking(@RequestBody BookingModel booking) {
        return bookingRepository.save(booking);
    }

    // DELETE API
    @DeleteMapping("/delete/{id}")
    public String deleteBooking(@PathVariable int id) {
        bookingRepository.deleteById(id);
        return "Booking Deleted Successfully";
    }
}