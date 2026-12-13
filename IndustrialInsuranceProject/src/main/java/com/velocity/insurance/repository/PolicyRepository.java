package com.velocity.insurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.velocity.insurance.entity.Policy;

public interface PolicyRepository extends JpaRepository<Policy, Long> {

}
