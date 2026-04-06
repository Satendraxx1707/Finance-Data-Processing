package com.satendra.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.satendra.entity.User;
import com.satendra.enums.UserStatus;



public interface UserRepository extends JpaRepository<User, Long> {
	
	
	//  custom query 
	
	Optional<User> findByEmail(String email);
	
	List<User> findByStatus(UserStatus status);
	

}
