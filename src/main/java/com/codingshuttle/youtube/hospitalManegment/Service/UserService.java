package com.codingshuttle.youtube.hospitalManegment.Service;

import com.codingshuttle.youtube.hospitalManegment.Dto.UserRegistrationDto;
import com.codingshuttle.youtube.hospitalManegment.Entity.user;
import com.codingshuttle.youtube.hospitalManegment.Repo.UserRepository;
import com.codingshuttle.youtube.hospitalManegment.Execption.UserAlreadyExistsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
@Service
public class UserService {
    private final UserRepository userrepository;
    private final  PasswordEncoder passwordEncoder;
    public UserService(UserRepository userrepository,
                       PasswordEncoder passwordEncoder) {
        this.userrepository = userrepository;
        this.passwordEncoder = passwordEncoder;
    }
//    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public user registerUser(UserRegistrationDto dto){
        if(userrepository.findByEmail(dto.getEmail()).isPresent()){
            throw new UserAlreadyExistsException("Email already registered");
        }
        String encodedpassword=passwordEncoder.encode(dto.getPassword());
        user u=new user();
        u.setEmail(dto.getEmail());
        u.setFirstName(dto.getFirstName());
        u.setLastName(dto.getLastName());
        u.setPassword(encodedpassword);
        return userrepository.save(u);
    }
}
