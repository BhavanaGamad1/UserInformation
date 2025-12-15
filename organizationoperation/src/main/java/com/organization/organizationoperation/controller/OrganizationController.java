package com.organization.organizationoperation.controller;

import com.organization.organizationoperation.entity.Organization;
import com.organization.organizationoperation.service.OrganizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/organizations")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationService service;

    @GetMapping
    public List<Organization> getAllOrganizations() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Organization getOrgWithMembers(@PathVariable Long id) {
        return service.getOrganizationById(id);
    }
}
