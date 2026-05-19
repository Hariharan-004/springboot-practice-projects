package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Doto {
    @Id
    @GeneratedValue
    Long id;
    String title;
    String Description;
    Boolean isCompleted;
}
