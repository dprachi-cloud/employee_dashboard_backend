package com.example.employee_dashboard.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


//=======================USER ENTITY============================
    private Long id;
    private String name;
    private Integer age;
    private String gender;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;
    private String city;
    private String pincode;
    private Integer cibil;
    private String occupation;
    private Integer earning;
    private String email;
    private String password;
    private String phoneNumber;


}
