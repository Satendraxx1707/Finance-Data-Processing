package com.satendra.dto;

import com.satendra.enums.RoleType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

@NoArgsConstructor      //  MUST for jackson)
@AllArgsConstructor
public class UserRequestDTO {
	
	
	private String name;
    private String email;
    private String password;
    private RoleType role;

}
