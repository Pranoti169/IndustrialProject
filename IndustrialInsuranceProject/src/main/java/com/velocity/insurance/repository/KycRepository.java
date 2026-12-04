package com.velocity.insurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.velocity.insurance.entity.Kyc;

@Repository
public interface KycRepository extends JpaRepository<Kyc, Integer> {

}