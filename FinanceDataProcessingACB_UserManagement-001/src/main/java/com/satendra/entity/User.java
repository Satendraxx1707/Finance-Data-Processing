package com.satendra.entity;

import com.satendra.enums.RoleType;
import com.satendra.enums.UserStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required") 
    @Size(min = 3, max = 50, message = "Name must be between 3 to 50 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

  
    @Enumerated(EnumType.STRING)
    @NotNull(message = "Role is required")
    private RoleType role;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Status is required")
    private UserStatus status;
    
    
    
    
    @PrePersist
    public void setDefaultStatus() {
        if (this.status == null) {
            this.status = UserStatus.ACTIVE;
        }
    }
    
    
    
}