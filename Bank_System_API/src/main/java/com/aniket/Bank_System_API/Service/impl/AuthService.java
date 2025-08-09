package com.aniket.Bank_System_API.Service.impl;

import com.aniket.Bank_System_API.DTO.LoginRequest;
import com.aniket.Bank_System_API.DTO.RefreshTokenRequest;
import com.aniket.Bank_System_API.DTO.RegisterRequest;
import com.aniket.Bank_System_API.DTO.TokenPair;
import com.aniket.Bank_System_API.Entity.AppUser;
import com.aniket.Bank_System_API.Repositry.UserRepo;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;


    @Transactional
    public void registerUser(RegisterRequest registerRequest)
    {
        if(userRepo.existsByUsername(registerRequest.getUsername()))
        {
            throw new IllegalArgumentException("username is already in the use");
        }

        // create new user
        AppUser appUser = AppUser.builder()
                .fullName(registerRequest.getFullName())
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(registerRequest.getRole())
                .build();

        userRepo.save(appUser);
    }

   public TokenPair login(LoginRequest loginRequest)
   {
       // authenticate the user
       Authentication authentication = authenticationManager.authenticate(
               new UsernamePasswordAuthenticationToken(
                       loginRequest.getUsername(),
                       loginRequest.getPassword()
               )
       );

       // set authentication in security context
       SecurityContextHolder.getContext().setAuthentication(authentication);

       // generate Token Pair
       return jwtService.generateTokenPair(authentication);
   }

   public TokenPair refreshToken(@Valid RefreshTokenRequest request)
   {
       String refreshToken = request.getRefreshToken();

       if(!jwtService.isRefreshToken(refreshToken))
       {
           throw new IllegalArgumentException("invalid refresh refreshToken");
       }

       String user = jwtService.extractUsernameFromToken(refreshToken);
       UserDetails userDetails = userDetailsService.loadUserByUsername(user);

       if (userDetails == null) {
           throw new IllegalArgumentException("User not found");
       }

       UsernamePasswordAuthenticationToken authentication =
               new UsernamePasswordAuthenticationToken(
                       userDetails,
                       null,
                       userDetails.getAuthorities()
               );

       String accessToken = jwtService.generateAccessToken(authentication);

       return new TokenPair(accessToken, refreshToken);

   }
}
