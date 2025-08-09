package com.aniket.Bank_System_API.Service.impl;

import com.aniket.Bank_System_API.Entity.AppUser;
import com.aniket.Bank_System_API.Repositry.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDetailService implements UserDetailsService {

    private final UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser appUser = userRepo.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User not found"));
        return new User(

                appUser.getUsername(),
                appUser.getPassword(),
                getAuthority(appUser)
        );
    }

    private Collection<? extends GrantedAuthority> getAuthority(AppUser appUser) {
        GrantedAuthority authority = new SimpleGrantedAuthority(appUser.getRole().name());
        return List.of(authority);
    }
}
