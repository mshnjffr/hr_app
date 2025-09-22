package com.example.api.repository;

import com.example.api.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    List<Employee> findByDepartment(String department);
    
    List<Employee> findByOrganisationId(Long organisationId);
    
    Optional<Employee> findByEmail(String email);
    
    List<Employee> findByLastNameContainingIgnoreCase(String lastName);
}
