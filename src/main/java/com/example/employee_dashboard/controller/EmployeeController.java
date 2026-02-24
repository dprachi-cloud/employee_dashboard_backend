package com.example.employee_dashboard.controller;


import com.example.employee_dashboard.dto.LoginRequest;
import com.example.employee_dashboard.entity.Employee;
import com.example.employee_dashboard.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@RequiredArgsConstructor
@CrossOrigin("*")

public class EmployeeController {

    private final EmployeeService employeeService;


    // ============ REGISTER ============
    @PostMapping("register")
    public ResponseEntity<?> register(@RequestBody Employee employee){
        try{
            Employee saved = employeeService.registerEmployee(employee);
            return ResponseEntity.ok(saved);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }


    // ============ LOGIN ============
    @PostMapping("login")
    public ResponseEntity<?> login(@RequestBody LoginRequest employee){
        try{
            Employee loggedIn = employeeService.loginEmployee(
                    employee.getEmail(),
                    employee.getPassword()
            );
            return ResponseEntity.ok(loggedIn);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }


    //====================METHOD TO SEND THE DATA===================
    @PostMapping("employee")
    public Employee postEmployee(@RequestBody Employee employee) {
        return employeeService.postEmployee(employee);
    }

//====================METHOD FOR  GETTING ALL DATA================

    @GetMapping("employees")
    public List<Employee> getAllEmployees(){
        return employeeService.getAllEmployees();

    }

//========================DELETE DATA=============================

@DeleteMapping("employee/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id){
        try{
            employeeService.deleteEmployee(id);
            return new  ResponseEntity<>("Employee with " + id+ " deleted successfully", HttpStatus.OK);
        }
        catch(Exception e){
        return new  ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);}
    }


//=================ENDPOINT IF GETTING EMPLOYEE========
@GetMapping("employee/{id}")
    public ResponseEntity<?>getEmployeeById(@PathVariable Long id){
        Employee employee= employeeService.getEmployee(id);

        if(employee ==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employee);
    }

//================UPDATE EMPLOYEE=======================

    @PatchMapping("employee/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody Employee employee){
        Employee updatedEmployee = employeeService.updateEmployee(id, employee);
        if(updatedEmployee ==null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        return ResponseEntity.ok(updatedEmployee);
    }

}
