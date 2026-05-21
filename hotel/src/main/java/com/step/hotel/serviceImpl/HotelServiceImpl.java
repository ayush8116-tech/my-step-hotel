package com.step.hotel.serviceImpl;

import com.step.hotel.model.Hotel;
import com.step.hotel.service.HotelService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelServiceImpl implements HotelService {
    @Override
    public List<Hotel> listHotels(String city) {
        return List.of();
    }
}
