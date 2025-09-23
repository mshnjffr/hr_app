package com.example.api.service;

import com.example.api.entity.Employee;
import com.example.api.repository.EmployeeRepository;
import com.example.api.repository.OrganisationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeService {
    
    private final EmployeeRepository employeeRepository;
    private final OrganisationRepository organisationRepository;
    
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + id));
    }
    
    public Employee createEmployee(Employee employee) {
        Optional<Employee> existingEmployee = employeeRepository.findByEmail(employee.getEmail());
        if (existingEmployee.isPresent()) {
            throw new IllegalArgumentException("Employee with email " + employee.getEmail() + " already exists");
        }
        
        if (employee.getOrganisationId() != null) {
            boolean organisationExists = organisationRepository.existsById(employee.getOrganisationId());
            if (!organisationExists) {
                throw new EntityNotFoundException("Organisation not found with id: " + employee.getOrganisationId());
            }
        }
        
        return employeeRepository.save(employee);
    }
    
    public Employee updateEmployee(Long id, Employee updatedEmployee) {
        Employee employee = getEmployeeById(id);
        
        if (!employee.getEmail().equals(updatedEmployee.getEmail())) {
            Optional<Employee> existingEmployee = employeeRepository.findByEmail(updatedEmployee.getEmail());
            if (existingEmployee.isPresent()) {
                throw new IllegalArgumentException("Email " + updatedEmployee.getEmail() + " is already in use");
            }
        }
        
        if (updatedEmployee.getOrganisationId() != null) {
            boolean organisationExists = organisationRepository.existsById(updatedEmployee.getOrganisationId());
            if (!organisationExists) {
                throw new EntityNotFoundException("Organisation not found with id: " + updatedEmployee.getOrganisationId());
            }
        }
        
        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());
        employee.setDepartment(updatedEmployee.getDepartment());
        employee.setSalary(updatedEmployee.getSalary());
        employee.setOrganisationId(updatedEmployee.getOrganisationId());
        
        return employeeRepository.save(employee);
    }
    
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employeeRepository.delete(employee);
    }
    
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }
    
    public List<Employee> getEmployeesByOrganisationId(Long organisationId) {
        return employeeRepository.findByOrganisationId(organisationId);
    }
}
