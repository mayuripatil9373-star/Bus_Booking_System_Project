package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.exception.UserNotFoundException;
import com.example.model.User;
import com.example.repository.UserRepository;

import java.util.List;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;

	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	public User createUser(User user) {
		return userRepository.save(user);
	}

	public void deleteUser(int id) {
		userRepository.deleteById(id);
	}
	
	public boolean validateUser(int userId) {
	    return userRepository.existsById(userId);
	}


	 public User updateUser(int userId, User updatedUser) {
	        User existingUser = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));

	        existingUser.setName(updatedUser.getName());
	        existingUser.setName(updatedUser.getName());
	        existingUser.setEmail(updatedUser.getEmail());
	        existingUser.setPhoneNo(updatedUser.getPhoneNo());
	        existingUser.setPassword(updatedUser.getPassword()); 

	        return userRepository.save(existingUser);
	    }

	public User getUserById(int id) {
		return userRepository.findById(id).orElse(null);
	}
}
