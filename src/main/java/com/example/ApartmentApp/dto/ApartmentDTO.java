package com.example.ApartmentApp.dto;
 
import lombok.*;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApartmentDTO {
 
    private String owner;
    private String apartmentname;
    private String flatno;
    private int floorno;
    private String contactno;
}