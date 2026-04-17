package com.example.rapido.Entity;
import com.example.rapido.Entity.Customer;
import com.example.rapido.Entity.CabDriver;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pickupLocation;
    private String dropLocation;
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private CabDriver driver;


    }

