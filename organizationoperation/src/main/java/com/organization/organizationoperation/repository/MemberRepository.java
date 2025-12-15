package com.organization.organizationoperation.repository;

import com.organization.organizationoperation.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
