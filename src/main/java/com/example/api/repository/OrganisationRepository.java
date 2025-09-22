package com.example.api.repository;

import com.example.api.entity.Organisation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrganisationRepository extends JpaRepository<Organisation, Long> {
    
    Optional<Organisation> findByName(String name);
    
    List<Organisation> findByIndustry(String industry);
    
    List<Organisation> findByNumberOfEmployeesGreaterThan(Integer numberOfEmployees);
}
