package com.example.rapido.Repository;
import com.example.rapido.Entity.Booking;
import com.example.rapido.Repository.CustomerRepository;
import com.example.rapido.Repository.CabDriverRepository;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
