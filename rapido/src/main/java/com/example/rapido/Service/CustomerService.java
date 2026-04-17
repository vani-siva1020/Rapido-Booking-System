package com.example.rapido.Service;
import com.example.rapido.Entity.Customer;
import com.example.rapido.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class CustomerService {
    @Autowired
    private CustomerRepository repository;

    public Customer saveCustomer(Customer customers) {
        return repository.save(customers);
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }
    public Customer getCustomerById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }
}
