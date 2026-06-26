package com.employeeapi.controller;

import com.employeeapi.entity.EmployeeEntity;
import com.employeeapi.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class EmployeeController {

    @Autowired
    private UserServiceImpl userService;

    // CREATE
    @PostMapping
    public EmployeeEntity saveUser(@RequestBody EmployeeEntity user) {
        return userService.saveUser(user);
    }
// getall
    @GetMapping
    public List<EmployeeEntity> getAllUsers() {
        return userService.getAllUsers();
    }


    //update
    @PutMapping
    public EmployeeEntity updateUsers(@RequestBody EmployeeEntity user){
        return userService.updateUser(user);
    }

// one field updation
    @PatchMapping("/{id}")
    public EmployeeEntity patchUser(@PathVariable Long id, @RequestBody EmployeeEntity user) {

        return userService.patchUser(id, user);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return ResponseEntity.ok("User deleted successfully");
    }









    }