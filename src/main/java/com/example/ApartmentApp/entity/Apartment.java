package com.example.ApartmentApp.entity;
 
import jakarta.persistence.*;
import lombok.*;
 
@Entity
@Table(name = "apartment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Apartment {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
 
    private String owner;
    private String apartmentname;
    private String flatno;
    private int floorno;
    private String contactno;
}