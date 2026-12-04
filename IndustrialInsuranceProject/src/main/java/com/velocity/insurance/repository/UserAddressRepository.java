
package com.velocity.insurance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.velocity.insurance.entity.UserAddress;

public interface UserAddressRepository
        extends JpaRepository<UserAddress, Long> {

    List<UserAddress> findByUserId(Integer userId);

}
