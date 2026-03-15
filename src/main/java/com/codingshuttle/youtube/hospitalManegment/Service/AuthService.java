package com.codingshuttle.youtube.hospitalManegment.Service;

import com.codingshuttle.youtube.hospitalManegment.Dto.LoginRequest;
import com.codingshuttle.youtube.hospitalManegment.Entity.user;
import com.codingshuttle.youtube.hospitalManegment.Repo.UserRepository;
import com.codingshuttle.youtube.hospitalManegment.auth.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String login(LoginRequest request){

        user user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("Invalid password");
        }

        return "Your Login Susessfully";
    }
}