package com.example.project.controller;

import com.example.project.entity.Employee;
import com.example.project.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping("/get/all")
    public ResponseEntity<List<Employee>> getAll(){

        return new ResponseEntity<List<Employee>>(employeeRepository.findAll(), HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<String> insertData(@RequestBody Employee employee){

        employeeRepository.save(employee);

        return new ResponseEntity<String>("Data insert Successfully", HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteDataById(@PathVariable Integer id){

        employeeRepository.deleteById(id);

        return new ResponseEntity<String>("Deleted Successfully", HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Integer id){

        Employee employee = employeeRepository.findById(id).get();

        return new ResponseEntity<Employee>(employee, HttpStatus.OK);
    }
}
