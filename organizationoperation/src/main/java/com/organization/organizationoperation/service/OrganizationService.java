package com.organization.organizationoperation.service;


import com.organization.organizationoperation.entity.Organization;
import com.organization.organizationoperation.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrganizationService {

    private final OrganizationRepository orgRepo;

    // gobal level exception handling
    public Organization getOrganizationById(Long id) {
        return orgRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Organization not found: " + id));
    }

    public List<Organization> getAll() {
        return orgRepo.findAll();
    }
}
