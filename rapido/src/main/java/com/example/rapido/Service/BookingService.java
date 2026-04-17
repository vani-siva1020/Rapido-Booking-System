package com.example.rapido.Service;
import com.example.rapido.Entity.Booking;
import com.example.rapido.Entity.CabDriver;
import com.example.rapido.Entity.Customer;
import com.example.rapido.Repository.BookingRepository;
import com.example.rapido.Repository.CabDriverRepository;
import com.example.rapido.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {
         @Autowired
        private BookingRepository bookingRepo;

        @Autowired
        private CustomerRepository customerRepo;

        @Autowired
        private CabDriverRepository driverRepo;

        public Booking saveBooking(Booking booking) {
            Customer customer = customerRepo.findById(booking.getCustomer().getId())
                    .orElseThrow(() -> new RuntimeException("Customer not found"));
            CabDriver driver = driverRepo.findById(booking.getDriver().getId())
                    .orElseThrow(() -> new RuntimeException("Driver not found"));
            booking.setCustomer(customer);
            booking.setDriver(driver);

            customer.getBookings().add(booking);
            driver.getBookings().add(booking);
            System.out.println("Customer: " + booking.getCustomer());
            System.out.println("Driver: " + booking.getDriver());

            return bookingRepo.save(booking);
        }

        public List<Booking> getAllBookings() {
            return bookingRepo.findAll();
        }
    }