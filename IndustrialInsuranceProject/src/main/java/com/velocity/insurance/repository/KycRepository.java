package com.velocity.insurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.velocity.insurance.entity.Kyc;

public interface KycRepository extends JpaRepository<Kyc, Integer> {

}
