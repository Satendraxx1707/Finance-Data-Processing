package com.satendra.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.satendra.dto.UserRequestDTO;
import com.satendra.dto.UserResponseDTO;
import com.satendra.entity.User;
import com.satendra.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor  // For CI 


public class UserController {
	
	 // CI 
	  private final UserService userService;
	  
	  @PostMapping
	    public UserResponseDTO createUser(@RequestBody UserRequestDTO dto) {
	        return userService.createUser(dto);
	    }

	    @GetMapping("/{id}")
	    public UserResponseDTO getUser(@PathVariable Long id) {
	        return userService.getUser(id);
	    }
	    
	    @GetMapping("/findByPage")
	    public List<User> getUserByPage(@RequestParam int pageNumber,@RequestParam int pageSize, @RequestParam  String sortInput){
	    
	     List<User> getUserList = userService.getUsersbasedOnPage(pageNumber, pageSize, sortInput);
	    		 
	    		 
	    		 return getUserList;
	    
	}
	    
	    
	    
	 //  Soft Delete API
	    
	    @DeleteMapping("/{id}")
	    public String deleteUser(@PathVariable Long id) {
	        userService.deleteUser(id);
	        return "User deleted successfully (Soft Delete)";
	    }
	    
	    
}


