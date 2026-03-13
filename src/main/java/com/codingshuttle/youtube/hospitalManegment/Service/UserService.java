package com.codingshuttle.youtube.hospitalManegment.Service;

import com.codingshuttle.youtube.hospitalManegment.Dto.UserRegistrationDto;
import com.codingshuttle.youtube.hospitalManegment.Entity.user;
import com.codingshuttle.youtube.hospitalManegment.Repo.UserRepository;
import com.codingshuttle.youtube.hospitalManegment.Execption.UserAlreadyExistsException;
import org.springframework.stereotype.Service;

//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
@Service
public class UserService {
    private final UserRepository userrepository;
    public UserService(UserRepository userrepository){
        this.userrepository=userrepository;
    }
//    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public user registerUser(UserRegistrationDto dto){
        if(userrepository.findByEmail(dto.getEmail()).isPresent()){
            throw new UserAlreadyExistsException("Email already registered");
        }
        user u=new user();
        u.setEmail(dto.getEmail());
        u.setFirstName(dto.getFirstName());
        u.setLastName(dto.getLastName());
        u.setPassword(dto.getPassword());
        return userrepository.save(u);
    }
}
