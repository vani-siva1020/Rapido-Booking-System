package com.example.rapido.Controller;
import com.example.rapido.Entity.CabDriver;
import com.example.rapido.Service.CabDriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")

public class CabDriverController {
    @Autowired
    private CabDriverService service;

    @PostMapping
    public CabDriver addDriver(@RequestBody CabDriver driver) {
        return service.saveDriver(driver);
    }

    @GetMapping
    public List<CabDriver> getDrivers() {
        return service.getAllDrivers();
    }
}
