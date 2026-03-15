package com.codingshuttle.youtube.hospitalManegment.controller;

import com.codingshuttle.youtube.hospitalManegment.Dto.UserRegistrationDto;
import com.codingshuttle.youtube.hospitalManegment.Entity.user;
import com.codingshuttle.youtube.hospitalManegment.Service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
//

@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    public user createUser(@RequestBody UserRegistrationDto dto){
        return userService.registerUser(dto);
    }
}