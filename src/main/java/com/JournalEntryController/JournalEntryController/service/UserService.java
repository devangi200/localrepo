
package com.JournalEntryController.JournalEntryController.service;

import com.JournalEntryController.JournalEntryController.entity.User;
import com.JournalEntryController.JournalEntryController.Repository.UserRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    // Constructor Injection
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // CREATE USER
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // GET ALL USERS
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // GET USER BY ID
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // UPDATE USER
    public User updateUser(Long id, User newUser) {

        User existingUser = userRepository.findById(id).orElse(null);

        if (existingUser == null) {
            return null;
        }

        existingUser.setUserName(newUser.getUserName());
        existingUser.setPassword(newUser.getPassword());

        return userRepository.save(existingUser);
    }

    // DELETE USER
    public User deleteUser(Long id) {

        User user = userRepository.findById(id).orElse(null);

        if (user == null) {
            return null;
        }

        userRepository.delete(user);

        return user;
    }
}
