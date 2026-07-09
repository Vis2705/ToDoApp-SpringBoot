package com.spring.helloworld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class ToDo {
    @Id
    @GeneratedValue
    Long id;
    String task;
    String description;
    boolean isCompleted;
}
