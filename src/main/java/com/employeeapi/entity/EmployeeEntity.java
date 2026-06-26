package com.employeeapi.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name= "employee")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeEntity {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private  String name;
  private String department;
  private double salary;






}
