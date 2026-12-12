package com.velocity.insurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.velocity.insurance.entity.PolicyType;

public interface PolicyTypeRepository
        extends JpaRepository<PolicyType, Long> {

    boolean existsByNameIgnoreCase(String name);
}
