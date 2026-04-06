package com.satendra.dto;

import com.satendra.enums.RoleType;
import com.satendra.enums.UserStatus;

import lombok.Builder;
import lombok.Data;



@Data
public class UserResponseDTO {
	
	
	 private Long id;
	    private String name;
	    private String email;
	    
	    private RoleType role;
	    private UserStatus status;

}
