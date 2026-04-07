package com.example.vehiclerentalbackend1.Dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JwtResponse {

    private String username;
    private String jwtToken;

}
