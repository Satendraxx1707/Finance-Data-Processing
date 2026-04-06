package com.satendra.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.satendra.dto.UserRequestDTO;
import com.satendra.dto.UserResponseDTO;
import com.satendra.entity.User;
import com.satendra.enums.UserStatus;
import com.satendra.exception.ResourceNotFoundException;
import com.satendra.repository.UserRepository;

import lombok.Builder;
import lombok.RequiredArgsConstructor;


 // ---->>>> constructor injection
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	// filed injection * --- nO autowired

	private final UserRepository userRepository;

	@Override
	public UserResponseDTO createUser(UserRequestDTO dto) {
		// TODO Auto-generated method stub

		User user = new User();

		user.setName(dto.getName());
		user.setEmail(dto.getEmail());
		user.setPassword(dto.getPassword());
		user.setRole(dto.getRole());
		user.setStatus(UserStatus.ACTIVE); // default active

		User saved = userRepository.save(user);

		// Entity → DTO mapping (without builder)
		UserResponseDTO response = new UserResponseDTO();

		response.setId(saved.getId());
		response.setName(saved.getName());
		response.setEmail(saved.getEmail());
		response.setRole(saved.getRole());
		response.setStatus(saved.getStatus());

		return response;
	}

	// return saved;

	// 02

	@Override
	public UserResponseDTO getUser(Long id) {

		User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

		// Entity → DTO mapping
		UserResponseDTO response = new UserResponseDTO();

		response.setId(user.getId());
		response.setName(user.getName());
		response.setEmail(user.getEmail());
		response.setRole(user.getRole());
		response.setStatus(user.getStatus());

		return response;
	}


	
	
	
	 @Override
	    public List<User> getUsersbasedOnPage(int pageNumber, int pageSize, String sortInput) {

	        try {
	            Page<User> userPage = userRepository.findAll(
	                    PageRequest.of(pageNumber, pageSize, Sort.by(sortInput).descending())
	            );

	            return userPage.getContent();

	        } catch (Exception e) {
	            throw new RuntimeException("Error while fetching paginated users: " + e.getMessage());
	        }
	    }

	
	
	
	
	
	
	
	
	   @Override
	    public void deleteUser(Long id) {

	        User user = userRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

	        user.setStatus(UserStatus.INACTIVE); // Soft delete
	        userRepository.save(user);
	    }
	}
	
	
	
	
	
	

