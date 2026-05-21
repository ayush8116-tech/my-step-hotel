package com.step.hotel.service;

import com.step.hotel.model.Hotel;

import java.util.List;

public interface HotelService {
    List<Hotel> listHotels(String city);
}
