package com.velocity.insurance.service;

import com.velocity.insurance.entity.UserData;

public interface UserDataService {

    UserData registerUser(String name, String email, String rawPassword);
}
