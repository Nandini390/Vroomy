package com.example.vehiclerentalbackend1.Controller;

import com.example.vehiclerentalbackend1.Models.Rental;
import com.example.vehiclerentalbackend1.Models.User;
import com.example.vehiclerentalbackend1.Repository.RentalRepo;
import com.example.vehiclerentalbackend1.Repository.UserRepo;
import com.example.vehiclerentalbackend1.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.security.Principal;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class Controller {

    @Autowired
    private UserService userService;

    @Autowired
    private RentalRepo rentalRepo;

    @Autowired
    private UserRepo userRepo;

    @GetMapping("/hello")
    public String hello(){
        return "Hi there";
    }

    @PostMapping("/rent")
    public Rental rentVehicle(@RequestBody Rental rental, Principal principal) {

        User user = userRepo.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        rental.setUser(user);

        return rentalRepo.save(rental);
    }

    @GetMapping("/my-rentals")
    public Page<Rental> getMyRentals(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            Principal principal
    ) {
        User user = userRepo.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        return rentalRepo.findByUser(user, pageable);
    }

    @DeleteMapping("/rental/{id}")
    public ResponseEntity<String> deleteRental(@PathVariable Long id) {

        rentalRepo.deleteById(id);
        return ResponseEntity.ok("Deleted");
    }

}