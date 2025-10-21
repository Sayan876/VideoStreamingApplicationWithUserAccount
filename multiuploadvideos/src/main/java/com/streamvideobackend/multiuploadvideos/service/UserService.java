package com.streamvideobackend.multiuploadvideos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.streamvideobackend.multiuploadvideos.dto.User;
import com.streamvideobackend.multiuploadvideos.repository.UserRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepository; 
	
	public User postUser(User user) {
		return userRepository.save(user);
	}
	
	public List<User> getAllUsers(){
		return userRepository.findAll();
	}
	
	public User getUserById(int id) {
		return userRepository.findById(id).orElse(null);
	}
	
	public void deleteUserById(int id) {
		if(!userRepository.existsById(id)) {
			throw new EntityNotFoundException(id + " couldn't find that");
		}else {
			userRepository.deleteById(id);
		}
	}
	
	public User updateUser(int id, User user) {
		Optional<User> optUser = userRepository.findById(id);
		if(optUser.isPresent()) {
			User existingUser = optUser.get();
			existingUser.setName(user.getName());
			existingUser.setPassword(user.getPassword());
			existingUser.setEmail(user.getEmail());
			return userRepository.save(existingUser);
		}
		return null; 
	}
	
	public User verifypass(String email, String password) {
		return userRepository.verifyByUser(email, password);
	}

}
