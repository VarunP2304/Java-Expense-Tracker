package com.springboot.varunp.expense_tracker.Models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data //Lombok generates setters and getters , toString()
public class Client {
    @Id //shows this is primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //fields(variables) always camelCase and private

    @Column(nullable = false)
    private String name;
}
