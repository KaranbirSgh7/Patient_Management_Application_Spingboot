package com.pm.authenticateservice.controller;

import com.pm.authenticateservice.Service.AuthenticateService;
import com.pm.authenticateservice.dto.LoginRequestDTO;
import com.pm.authenticateservice.dto.LoginResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class LoginController {

    private final AuthenticateService authenticateService;

    public LoginController(AuthenticateService authenticateService) {
        this.authenticateService = authenticateService;
    }

    @Operation(summary = "Generate token for user Login")
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO) {

         System.out.println(loginRequestDTO.toString());
         Optional<String> token=authenticateService.authenticate(loginRequestDTO);
         return token.map(s -> ResponseEntity.ok(new LoginResponseDTO(s))).orElseGet(() -> ResponseEntity.badRequest().build());

    }

    @Operation(summary = "Validate the token")
    @GetMapping("/validate")
    public ResponseEntity<Void>  validateToken(@RequestHeader("Authorization") String authHeader){
        System.out.println("Begin Validate ...");
        return authenticateService.validateToken(authHeader.substring(7))?
                ResponseEntity.ok().build()
                :ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();


    }

}
