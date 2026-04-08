package com.example.vehiclerentalbackend1.Service;

import com.example.vehiclerentalbackend1.Models.Rental;
import com.example.vehiclerentalbackend1.Models.User;
import com.example.vehiclerentalbackend1.Repository.RentalRepo;
import com.example.vehiclerentalbackend1.Repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.security.Principal;

@Service
@RequiredArgsConstructor
public class UserService {

    private UserRepo userRepo;
    private RentalRepo rentalRepo;

    public Rental RentVehicle(Rental rental, Principal principal) {
        User user = userRepo.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        rental.setUser(user);
        return rentalRepo.save(rental);
    }

    public Page<Rental> getMyRentals(Principal principal, Pageable pageable) {
        User user = userRepo.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return rentalRepo.findByUser(user, pageable);
    }

    public String deleteRental(Long id){
        rentalRepo.deleteById(id);
        return "deleted";
    }

}
