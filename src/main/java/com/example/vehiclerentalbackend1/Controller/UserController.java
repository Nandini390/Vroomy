package com.example.vehiclerentalbackend1.Controller;

import com.example.vehiclerentalbackend1.Models.Rental;
import com.example.vehiclerentalbackend1.Repository.RentalRepo;
import com.example.vehiclerentalbackend1.Service.AuthService;
import com.example.vehiclerentalbackend1.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.security.Principal;

@RestController
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UserController {

    private final AuthService authService;
    private final RentalRepo rentalRepo;
    private final UserService userService;


    @PostMapping("/rent")
    public ResponseEntity<Rental> rentVehicle(@RequestBody Rental rental, Principal principal) {
        Rental response=userService.RentVehicle(rental,principal);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my-rentals")
    public ResponseEntity<Page<Rental>> getMyRentals(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            Principal principal
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Rental> response=userService.getMyRentals(principal,pageable);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/rental/{id}")
    public ResponseEntity<String> deleteRental(@PathVariable Long id) {
        String response=userService.deleteRental(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}