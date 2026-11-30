package com.JournalEntryController.JournalEntryController.controller;

import com.JournalEntryController.JournalEntryController.entity.User;
import com.JournalEntryController.JournalEntryController.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@Tag(name = "User Management",
        description = "APIs for managing users")
public class UserController {

    @Autowired
    private UserService userService;

    // CREATE USER
    @PostMapping
    @Operation(
            summary = "Create User",
            description = "Creates a new user in the database"
    )
    public User createUser(@RequestBody User user) {

        return userService.saveUser(user);
    }

    // GET ALL USERS
    @GetMapping
    @Operation(
            summary = "Get All Users",
            description = "Retrieves all users from the database"
    )
    public List<User> getAllUsers() {

        return userService.getAllUsers();
    }

    // GET USER BY ID
    @GetMapping("/{id}")
    @Operation(
            summary = "Get User By ID",
            description = "Retrieves a user using their ID"
    )
    public User getUserById(@PathVariable Long id) {

        return userService.getUserById(id);
    }

    // UPDATE USER
    // UPDATE USER
    @PutMapping("/{id}")
    @Operation(
            summary = "Update User",
            description = "Updates an existing user"
    )
    public User updateUser(
            @PathVariable Long id,
            @RequestBody User user) {

        return userService.updateUser(id, user);
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete User",
            description = "Deletes a user using their ID"
    )
    public String deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return "User deleted successfully";
    }
}
