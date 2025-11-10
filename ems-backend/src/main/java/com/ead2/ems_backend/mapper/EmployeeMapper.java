package com.ead2.ems_backend.mapper;

import com.ead2.ems_backend.dto.EmployeeDto;
import com.ead2.ems_backend.entity.Employee;

public class EmployeeMapper {
    public static EmployeeDto maptoEmployeeDto(Employee employee) {
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),

                employee.getProfilePicture(),
                employee.getDateOfBirth(),
                employee.getJoinDate(),
                employee.getMobileNo(),
                employee.getAddress()

        );
    }
    public static Employee maptoEmployee(EmployeeDto employeeDto) {
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail(),

                employeeDto.getProfilePicture(),
                employeeDto.getDateOfBirth(),
                employeeDto.getJoinDate(),
                employeeDto.getMobileNo(),
                employeeDto.getAddress()

        );
    }
}
