
package com.velocity.insurance.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.velocity.insurance.util.AddressResponse;
import com.velocity.insurance.entity.UserAddress;
import com.velocity.insurance.exception.UserNotFoundException;
import com.velocity.insurance.repository.UserAddressRepository;
import com.velocity.insurance.repository.UserRepository;

@Service
public class UserAddressService {

    private final UserRepository userRepository;
    private final UserAddressRepository addressRepository;

    public UserAddressService(
            UserRepository userRepository,
            UserAddressRepository addressRepository) {

        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
    }

    public List<AddressResponse> getUserAddresses(Integer userId) {

        // Step 1: Check whether user exists
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(
                    "User not found with ID: " + userId
            );
        }

        // Step 2: Fetch all addresses of user
        List<UserAddress> addresses =
                addressRepository.findByUserId(userId);

        // Step 3: Convert Entity into DTO
        List<AddressResponse> response = addresses.stream()
                .map(address -> new AddressResponse(
                        address.getCity(),
                        address.getState(),
                        address.getPincode()
                ))
                .toList();

        // Step 4: Return all addresses
        return response;
    }
}
