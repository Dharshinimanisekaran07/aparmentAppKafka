package com.example.ApartmentApp.service;
 
import java.util.List;
 
import com.example.ApartmentApp.dto.ApartmentDTO;
import com.example.ApartmentApp.entity.Apartment;
 
public interface ApartmentService {
 
    String createApartment(ApartmentDTO dto);
 
    List<Apartment> getAllApartments();
 
    Apartment getApartmentById(Integer id);
 
    String updateApartment(Integer id, ApartmentDTO dto);
 
    String deleteApartment(Integer id);
 
}