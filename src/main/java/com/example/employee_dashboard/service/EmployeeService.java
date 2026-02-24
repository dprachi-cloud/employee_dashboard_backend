package com.example.employee_dashboard.service;

import com.example.employee_dashboard.entity.Employee;
import com.example.employee_dashboard.repositry.EmployeeRepositry;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import java.time.LocalDate;
import java.time.Period;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepositry  employeeRepositry;
    private Integer calculateAge(LocalDate dob) {
        if (dob == null) return 0;
        return Period.between(dob, LocalDate.now()).getYears();
    }



    // ============ REGISTER ==================
    public Employee registerEmployee(Employee employee) {

        if(employeeRepositry.findByEmail(employee.getEmail()).isPresent()){
            throw new RuntimeException("Email already exists");
        }

        return employeeRepositry.save(employee);
    }


    // ============ LOGIN ==================
    public Employee loginEmployee(String email, String password) {

        Optional<Employee> employeeOptional = employeeRepositry.findByEmail(email);

        if(employeeOptional.isPresent()){
            Employee employee = employeeOptional.get();

            if(employee.getPassword().equals(password)){
                return employee;
            }
            else{
                throw new RuntimeException("Invalid Password");
            }
        }

        throw new RuntimeException("User not found");
    }


//===============to add employeee===========

    public Employee postEmployee(Employee employee){
        employee.setAge(calculateAge(employee.getDob()));
        return employeeRepositry.save(employee);
    }
    public List<Employee> getAllEmployees() {
   return employeeRepositry.findAll(); }

//===============DELETE=================
    public void deleteEmployee(Long id){
        if(!employeeRepositry.existsById(id)){
            throw new EntityNotFoundException("Employee with id "+ id + " is not found");
        }
        employeeRepositry.deleteById(id);
    }



    //============GETTING EMPLOYEE BYID========================
    public Employee getEmployee(Long id){
        return employeeRepositry.findById(id).orElse(null); //HERE THIS ELSE IS USED TO HANDLE THE OPTIONALEMPLOYEE WHICH IS NULL
    }


//========================UPDATE EMPLOYEE METHOD==================
    public Employee updateEmployee(Long id,Employee employee)
    {
        Optional<Employee> employeeOptional = employeeRepositry.findById(id);

        if (employeeOptional.isPresent()) {
            Employee existingEmployee = employeeOptional.get();
            existingEmployee.setName(employee.getName());
            existingEmployee.setGender(employee.getGender());
            existingEmployee.setDob(employee.getDob());
            existingEmployee.setAge(calculateAge(employee.getDob()));
            existingEmployee.setCity(employee.getCity());
            existingEmployee.setPincode(employee.getPincode());
            existingEmployee.setCibil(employee.getCibil());





//            existingEmployee.setPincode(String.valueOf(Integer.valueOf(String.valueOf(employee.getPincode()))));
//            existingEmployee.setCibil(Integer.valueOf(String.valueOf(employee.getCibil())));
            existingEmployee.setOccupation(employee.getOccupation());
            existingEmployee.setEarning(employee.getEarning());

//            existingEmployee.setEarning(Integer.valueOf(String.valueOf(employee.getEarning())));
            existingEmployee.setEmail(employee.getEmail());
            existingEmployee.setPhoneNumber(employee.getPhoneNumber());

            return employeeRepositry.save(existingEmployee);
        }
        return null;
    }
}
