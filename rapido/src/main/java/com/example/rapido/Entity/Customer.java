package com.example.rapido.Entity;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;
    private String location;
    @OneToMany(mappedBy = "customer",cascade=CascadeType.ALL)

    private List<Booking> bookings = new ArrayList<>();

}
