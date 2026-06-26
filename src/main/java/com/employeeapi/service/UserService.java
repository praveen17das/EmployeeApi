package com.employeeapi.service;

import com.employeeapi.entity.EmployeeEntity;

import java.util.List;

public interface UserService {

    EmployeeEntity saveUser(EmployeeEntity user);
    List<EmployeeEntity> getAllUsers();
    EmployeeEntity updateUser(EmployeeEntity user);
     EmployeeEntity patchUser(Long id, EmployeeEntity user);
}
