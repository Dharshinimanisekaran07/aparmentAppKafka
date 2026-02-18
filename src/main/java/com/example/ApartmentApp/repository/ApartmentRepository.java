package com.example.ApartmentApp.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ApartmentApp.entity.Apartment;
 
public interface ApartmentRepository extends JpaRepository<Apartment, Integer> {
}
