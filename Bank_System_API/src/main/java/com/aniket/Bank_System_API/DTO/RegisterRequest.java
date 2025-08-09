package com.aniket.Bank_System_API.DTO;

import com.aniket.Bank_System_API.Entity.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
    @NotBlank(message = "Full name is required!")
    @Size(min=3, max=50, message = "username must be between 3 and 50 character")
    private String fullName;

    @NotBlank(message = "username is required!")
    @Size(min=3, max=10, message = "username must be between 3 and 10 character")
    private String username;

    @NotBlank(message = "password is required!")
    @Size(min=3, message = "password must be atleast 3 character")
    private String password;


    private Role role;

}
