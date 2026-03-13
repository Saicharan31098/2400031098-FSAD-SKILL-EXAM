package com.example.SpringBoot.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BookingModel {

    @Id
    private int id;
    private String name;
    private String date;
    private String status;

    public BookingModel() {
        
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}