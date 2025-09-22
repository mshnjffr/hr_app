package com.example.api.service;

import com.example.api.entity.Organisation;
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
public class OrganisationService {
    
    private final OrganisationRepository organisationRepository;
    
    public List<Organisation> getAllOrganisations() {
        return organisationRepository.findAll();
    }
    
    public Organisation getOrganisationById(Long id) {
        return organisationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Organisation not found with id: " + id));
    }
    
    public Organisation createOrganisation(Organisation organisation) {
        return organisationRepository.save(organisation);
    }
    
    public Organisation updateOrganisation(Long id, Organisation organisationDetails) {
        Organisation organisation = getOrganisationById(id);
        
        organisation.setName(organisationDetails.getName());
        organisation.setAddress(organisationDetails.getAddress());
        organisation.setIndustry(organisationDetails.getIndustry());
        organisation.setNumberOfEmployees(organisationDetails.getNumberOfEmployees());
        
        return organisationRepository.save(organisation);
    }
    
    public void deleteOrganisation(Long id) {
        Organisation organisation = getOrganisationById(id);
        organisationRepository.delete(organisation);
    }
    
    public Optional<Organisation> findByName(String name) {
        return organisationRepository.findByName(name);
    }
    
    public List<Organisation> findByIndustry(String industry) {
        return organisationRepository.findByIndustry(industry);
    }
    
    public List<Organisation> findLargeOrganisations(Integer minEmployees) {
        return organisationRepository.findByNumberOfEmployeesGreaterThan(minEmployees);
    }
}
