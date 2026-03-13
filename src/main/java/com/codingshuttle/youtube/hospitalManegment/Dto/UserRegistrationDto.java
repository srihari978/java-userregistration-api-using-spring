package com.codingshuttle.youtube.hospitalManegment.Dto;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserRegistrationDto {
    private String firstName;
    private String lastName;
    @Column(unique = true)
    private String email;
    private String password;
}
