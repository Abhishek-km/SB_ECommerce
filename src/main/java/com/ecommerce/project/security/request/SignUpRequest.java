package com.ecommerce.project.security.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.Set;

@Data
public class SignUpRequest {
    @NotBlank
    @Size(min = 5 , message = "Username must be at least 5 character")
    private String username;

    @NotBlank
    @Size(max = 50)
    private String email;
    private Set<String> role;

    @NotBlank
    private String password;
}
