package com.velocity.insurance.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.velocity.insurance.entity.KycDetails;
public interface KycDetailsRepository extends JpaRepository<KycDetails, Integer>{

 boolean existsByUserId(Integer userId);

}
