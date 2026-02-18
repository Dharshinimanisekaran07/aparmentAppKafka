package com.example.ApartmentApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ApartmentApp.dto.ApartmentDTO;
import com.example.ApartmentApp.entity.Apartment;
import com.example.ApartmentApp.kafka.KafkaProducerService;
import com.example.ApartmentApp.repository.ApartmentRepository;

@Service
public class ApartmentServiceImpl implements ApartmentService {

    @Autowired
    private ApartmentRepository repo;

    @Autowired
    private KafkaProducerService kafkaProducer;

    private Apartment convertToEntity(ApartmentDTO dto) {
        Apartment apt = new Apartment();
        apt.setOwner(dto.getOwner());
        apt.setApartmentname(dto.getApartmentname());
        apt.setFlatno(dto.getFlatno());
        apt.setFloorno(dto.getFloorno());
        apt.setContactno(dto.getContactno());
        return apt;
    }

    @Override
    public String createApartment(ApartmentDTO dto) {
        Apartment apt = repo.save(convertToEntity(dto));
        String message = "Apartment CREATED with ID: " + apt.getId();
        kafkaProducer.sendMessage(message);
        return message;
    }

    @Override
    public List<Apartment> getAllApartments() {
        return repo.findAll();
    }

    @Override
    public Apartment getApartmentById(Integer id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Apartment not found with id " + id));
    }

    @Override
    public String updateApartment(Integer id, ApartmentDTO dto) {
        Apartment existing = getApartmentById(id);
        existing.setOwner(dto.getOwner());
        existing.setApartmentname(dto.getApartmentname());
        existing.setFlatno(dto.getFlatno());
        existing.setFloorno(dto.getFloorno());
        existing.setContactno(dto.getContactno());

        repo.save(existing);

        String message = "Apartment UPDATED with ID: " + id;
        kafkaProducer.sendMessage(message);
        return message;
    }

    @Override
    public String deleteApartment(Integer id) {
        Apartment existing = getApartmentById(id); 
        repo.delete(existing);

        String message = "Apartment DELETED with ID: " + id;
        kafkaProducer.sendMessage(message);
        return message;
    }
}