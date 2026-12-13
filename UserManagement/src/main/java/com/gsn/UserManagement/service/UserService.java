package com.gsn.usermanagement.service;

import java.util.List;
import java.util.function.Supplier;

import org.springframework.stereotype.Service;

import com.gsn.usermanagement.entity.User;
import com.gsn.usermanagement.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepo){
        this.userRepository = userRepo;
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User createUser(User user){
        return userRepository.save(user);
    }
    public User getUserById(Long id){
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with this id"));
        return user;
    }

    public User updateUser(Long id, User user){
        
        User existingUser = userRepository.findById(id).orElseThrow( () -> new RuntimeException("User not found with this id"));
        if(user != null){
            existingUser.setName(user.getName());
            existingUser.setEmail(user.getEmail());
            existingUser.setPassword(user.getPassword());
            return userRepository.save(existingUser);
        }
        return null;
    }

    public User deleteUser(Long id){
        User user = userRepository.findById(id).orElseThrow( () -> new RuntimeException("User not found with this id"));
        if(user != null){
            userRepository.delete(user);
        }
        return user;
    }
    
}
