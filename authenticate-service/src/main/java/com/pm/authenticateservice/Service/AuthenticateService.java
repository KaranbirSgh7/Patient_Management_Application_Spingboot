package com.pm.authenticateservice.Service;

import com.pm.authenticateservice.Repository.UserRepository;
import com.pm.authenticateservice.dto.LoginRequestDTO;
import com.pm.authenticateservice.dto.LoginResponseDTO;

import com.pm.authenticateservice.model.User;
import com.pm.authenticateservice.util.JwtUtil;

import io.jsonwebtoken.JwtException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.util.Optional;

@Service
public class AuthenticateService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthenticateService(UserService userService, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }


    public Optional<String> authenticate(LoginRequestDTO loginRequestDTO) {

        System.out.println(userService.getUser(loginRequestDTO.getEmail()).toString());
        Optional<String> token=userService.getUser(loginRequestDTO.getEmail())
                .filter(u -> passwordEncoder.matches(loginRequestDTO.getPassword(),u.getPassword()))
                .map(u -> jwtUtil.generateToken(u.getEmail(),u.getRole()));


        return token;

    }


    public Boolean validateToken(String token){
        try {
            jwtUtil.validateToken(token);
            System.out.println("validateToken");
            return true;
        }
        catch (JwtException exception){
            return false;
        }
    }

}
