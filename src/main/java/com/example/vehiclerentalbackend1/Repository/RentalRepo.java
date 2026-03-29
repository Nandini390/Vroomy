package com.example.vehiclerentalbackend1.Repository;

import com.example.vehiclerentalbackend1.Models.Rental;
import com.example.vehiclerentalbackend1.Models.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RentalRepo extends JpaRepository<Rental, Long> {
    List<Rental> findByUserId(Long userId);

    Page<Rental> findByUser(User user, Pageable pageable);
}
