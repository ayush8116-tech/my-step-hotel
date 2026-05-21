package com.step.hotel.controller;

import com.step.hotel.model.Hotel;
import com.step.hotel.serviceImpl.HotelServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HotelController {

    private final HotelServiceImpl hotelService;

    public HotelController(HotelServiceImpl hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping("/search/hotels")
    ResponseEntity<List<Hotel>> searchHotels(@RequestParam String city) {
        List<Hotel> hotels = hotelService.listHotels(city);

        return ResponseEntity.ok(hotels);
    }
}
