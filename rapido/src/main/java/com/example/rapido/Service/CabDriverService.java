package com.example.rapido.Service;
import com.example.rapido.Entity.CabDriver;
import com.example.rapido.Repository.CabDriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class CabDriverService {
    @Autowired
    private CabDriverRepository repository;

    public CabDriver saveDriver(CabDriver driver) {
        return repository.save(driver);
    }

    public List<CabDriver> getAllDrivers() {
        return repository.findAll();
    }
}
