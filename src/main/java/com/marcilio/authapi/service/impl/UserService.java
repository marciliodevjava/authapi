package com.marcilio.authapi.service.impl;

import com.marcilio.authapi.model.UserModel;

public interface UserService {
    public UserModel addUser(UserModel userModel);
    public UserModel getByEmail(String email);
}
