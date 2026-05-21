package com.step.hotel.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "hotels")
public class Hotel {
    @Id
    private String id;

    private final String hotelName;
    private final String city;
    private final String totalRooms;
    private final String availableRooms;

    public Hotel(String hotelName, String city, String totalRooms, String availableRooms) {
        this.hotelName = hotelName;
        this.city = city;
        this.totalRooms = totalRooms;
        this.availableRooms = availableRooms;
    }
}
