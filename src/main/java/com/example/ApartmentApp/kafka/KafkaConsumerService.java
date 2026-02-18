package com.example.ApartmentApp.kafka;
 
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
 
@Service
public class KafkaConsumerService {
 
    @KafkaListener(topics = "apartment-topic", groupId = "apartment-group")
    public void consume(String message) {
        System.out.println("Received Message: " + message);
    }
}