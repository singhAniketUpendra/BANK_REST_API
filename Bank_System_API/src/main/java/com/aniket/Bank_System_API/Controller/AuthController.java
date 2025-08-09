package com.aniket.Bank_System_API.Controller;

import com.aniket.Bank_System_API.DTO.LoginRequest;
import com.aniket.Bank_System_API.DTO.RefreshTokenRequest;
import com.aniket.Bank_System_API.DTO.RegisterRequest;
import com.aniket.Bank_System_API.DTO.TokenPair;
import com.aniket.Bank_System_API.Service.impl.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest request)
    {
        // save the new user to database and return success response.
        authService.registerUser(request);
        return ResponseEntity.ok("User registered successfully");
    }

   @PostMapping("/login")
    public ResponseEntity<?> login (@Valid @RequestBody LoginRequest loginRequest)
   {
       TokenPair tokenPair = authService.login(loginRequest);
       return ResponseEntity.ok(tokenPair);
   }

   @PostMapping("/refresh-token")
    public ResponseEntity<?> refreshToken(@Valid @RequestBody RefreshTokenRequest request)
   {
      TokenPair tokenPair = authService.refreshToken(request);
      return ResponseEntity.ok(tokenPair);
   }
}
