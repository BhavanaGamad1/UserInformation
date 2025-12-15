package com.organization.organizationoperation.repository;


import com.organization.organizationoperation.entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizationRepository extends JpaRepository<Organization, Long> { }

