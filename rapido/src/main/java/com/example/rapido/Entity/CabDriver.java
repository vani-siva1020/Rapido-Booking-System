package com.example.rapido.Entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.example.rapido.Entity.Booking;
import com.example.rapido.Entity.CabDriver;
import jakarta.persistence.*;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity

public class CabDriver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;
    private String vehicleNumber;
    private String currentLocation;
    private boolean available;
    @OneToMany(mappedBy = "driver",cascade=CascadeType.ALL)

    private List<Booking> bookings=new ArrayList<>();
}
