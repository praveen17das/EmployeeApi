package com.employeeapi.service;

import com.employeeapi.entity.EmployeeEntity;
import com.employeeapi.exception.ResourceNotFoundException;
import com.employeeapi.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private EmployeeRepo employeeRepo;

    // CREATE
    public EmployeeEntity saveUser(EmployeeEntity user) {

        return employeeRepo.save(user);
    }


    // get all
    public List <EmployeeEntity> getAllUsers(){
        return employeeRepo.findAll();
    }

    //update
    public EmployeeEntity updateUser(EmployeeEntity user){
        EmployeeEntity existingUser = employeeRepo.findById(user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + user));
        existingUser.setName(user.getName());
        existingUser.setDepartment(user.getDepartment());
        existingUser.setSalary(user.getSalary());
        return employeeRepo.save(existingUser);
    }




// get by id
    public EmployeeEntity getById(Long id){
      return employeeRepo.findById(id). orElseThrow(() -> new ResourceNotFoundException("user Id not found"+ id));

    }
// patch
    public EmployeeEntity patchUser(Long id, EmployeeEntity user) {
        EmployeeEntity existingUser = employeeRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + id
                        ));
        if (user.getName() != null) {
            existingUser.setName(user.getName());
        }

        if (user.getDepartment() != null) {
            existingUser.setDepartment(user.getDepartment());
        }



        return employeeRepo.save(existingUser);
    }
    // delete
    public void deleteUser(Long id) {

        EmployeeEntity existingUser = employeeRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + id
                        ));

        employeeRepo.delete(existingUser);
    }
    }


