package com.codingshuttle.youtube.hospitalManegment.controller;
import com.codingshuttle.youtube.hospitalManegment.Dto.UserRegistrationDto;
import com.codingshuttle.youtube.hospitalManegment.Entity.user;
import com.codingshuttle.youtube.hospitalManegment.Service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class userController {
    private final UserService userservice;
    public  userController(UserService userservice){
        this.userservice=userservice;
    }
    @PostMapping("/users")
    public user createUser(@RequestBody UserRegistrationDto dto){
               return userservice.registerUser(dto);
    }
}
