package com.satendra.service;

import java.util.List;

import com.satendra.dto.UserRequestDTO;
import com.satendra.dto.UserResponseDTO;
import com.satendra.entity.User;

public interface UserService {
	
	
	UserResponseDTO createUser(UserRequestDTO dto);
	
	UserResponseDTO getUser(Long id); 
	
	
	
	List<User>getUsersbasedOnPage(int pageNumber, int pageSize, String sortInput);
	
	public void deleteUser(Long id);
	
  
	
}
