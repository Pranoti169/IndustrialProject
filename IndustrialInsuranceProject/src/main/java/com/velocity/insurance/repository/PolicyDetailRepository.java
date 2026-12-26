package com.velocity.insurance.repository;

import com.velocity.insurance.entity.PolicyDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PolicyDetailRepository extends JpaRepository<PolicyDetail, Long> {

    Optional<PolicyDetail> findByPolicy_Id(Long policyId);

    @Modifying
    @Query("UPDATE PolicyDetail pd SET pd.viewCount = pd.viewCount + 1 WHERE pd.policy.id = :policyId")
    int incrementViewCountByPolicyId(@Param("policyId") Long policyId);
}