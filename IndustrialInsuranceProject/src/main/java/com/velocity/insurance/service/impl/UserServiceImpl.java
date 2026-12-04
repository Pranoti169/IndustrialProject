
package com.velocity.insurance.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.velocity.insurance.entity.User;
import com.velocity.insurance.exception.UserNotFoundException;
import com.velocity.insurance.exception.KycException;
import com.velocity.insurance.repository.UserRepository;
import com.velocity.insurance.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User getUserByFullName(String fullName) {

        User user = userRepository.findByFullName(fullName);

        if (user == null) {
            throw new UserNotFoundException(
                fullName + " is not present into database");
        }

        return user;
    }

    @Override
    public User getUserByEmail(String email) {

        User user1 = userRepository.findByEmail(email);

        if (user1 == null) {
            throw new UserNotFoundException(
                email + " is not present into database");
        }

        return user1;
    }

    @Override
    public User getUserByMobileNo(long mobileNumber) {

        User user1 = userRepository.findByMobileNo(mobileNumber);

        if (user1 == null) {
            throw new UserNotFoundException(
                mobileNumber + " is not present into database");
        }

        return user1;
    }

    @Override
    public User getUserByPanNumber(String panNumber) {

        User user1 = userRepository.findByPanNumber(panNumber);

        if (user1 == null) {
            throw new UserNotFoundException(
                panNumber + " is not present into database");
        }

        return user1;
    }

    @Override
    public User creatUser(User user) {

        user.setUserId(null);

        return userRepository.save(user);
    }
    @Override
    public User getUserById(Integer id) {

        return userRepository.findById(id)
            .orElseThrow(() -> new KycException(
                "USER_001",
                "User not found",
                HttpStatus.NOT_FOUND
            ));
    }
}
