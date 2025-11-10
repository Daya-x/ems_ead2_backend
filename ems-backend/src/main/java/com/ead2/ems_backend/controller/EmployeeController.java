package com.ead2.ems_backend.controller;

import com.ead2.ems_backend.dto.EmployeeDto;
import com.ead2.ems_backend.entity.Employee;
import com.ead2.ems_backend.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private EmployeeService employeeService;

    //add employee
    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto) {
      EmployeeDto savedEmployee =  employeeService.createEmployee(employeeDto);
      return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    //get employee
    @GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getEmployee(@PathVariable("id") Long employeeId) {
       EmployeeDto employeeDto=  employeeService.getEmployeeById(employeeId);
       return ResponseEntity.ok(employeeDto);
    }

    //get all employee
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
      List<EmployeeDto> employees =  employeeService.getAllEmployees();
      return ResponseEntity.ok(employees);
    }

    //update employee
    @PutMapping("{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("id") Long employeeId,@RequestBody EmployeeDto updatedEmployeeDto) {
       EmployeeDto employeeDto = employeeService.updateEmployee(employeeId, updatedEmployeeDto);
       return ResponseEntity.ok(employeeDto);
    }

    //delete employee
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long employeeId) {
        employeeService.deleteEmployee(employeeId);
        return ResponseEntity.ok("Employee deleted successfully");
    }
}
