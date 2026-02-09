package com.marcilio.authapi.service.impl.impl;

import com.marcilio.authapi.model.UserModel;
import com.marcilio.authapi.repository.UserRepository;
import com.marcilio.authapi.service.impl.UserService;
import com.marcilio.authapi.utils.EnconderPassword;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    private EnconderPassword enconderPassword;

    public UserServiceImpl(UserRepository userRepository,
                           EnconderPassword enconderPassword){
        this.userRepository = userRepository;
        this.enconderPassword = enconderPassword;
    }

    @Override
    public UserModel addUser(UserModel userModel) {
        userModel.setPassword(this.enconderPassword.encrypt(userModel.getPassword()));
        return this.userRepository.save(userModel);
    }

    @Override
    public UserModel getByEmail(String email) {
        return null;
    }
}
