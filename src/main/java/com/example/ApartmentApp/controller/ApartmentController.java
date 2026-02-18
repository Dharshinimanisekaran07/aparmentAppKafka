package com.example.ApartmentApp.controller;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import com.example.ApartmentApp.dto.ApartmentDTO;
import com.example.ApartmentApp.entity.Apartment;
import com.example.ApartmentApp.service.ApartmentService;
 
@RestController
@RequestMapping("/apartments")
public class ApartmentController {
 
    @Autowired
    private ApartmentService service;
 
    @PostMapping("/createApartment")
    public String create(@RequestBody ApartmentDTO dto) {
        return service.createApartment(dto);
    }
 
    @GetMapping("/getAllApartments")
    public List<Apartment> getAll() {
        return service.getAllApartments();
    }
 
    @GetMapping("/getApartmentById/{id}")
    public Apartment getById(@PathVariable Integer id) {
        return service.getApartmentById(id);
    }
 
    @PutMapping("/updateApartment/{id}")
    public String update(@PathVariable Integer id,
                         @RequestBody ApartmentDTO dto) {
        return service.updateApartment(id, dto);
    }
 
    @DeleteMapping("/deleteApartment/{id}")
    public String delete(@PathVariable Integer id) {
        return service.deleteApartment(id);
    }
}