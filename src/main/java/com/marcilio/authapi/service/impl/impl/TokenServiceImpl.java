package com.marcilio.authapi.service.impl.impl;

import com.marcilio.authapi.config.TokenUtil;
import com.marcilio.authapi.config.exceptions.UnauthorizadException;
import com.marcilio.authapi.config.token.MyToken;
import com.marcilio.authapi.dto.request.UserDto;
import com.marcilio.authapi.model.UserModel;
import com.marcilio.authapi.repository.UserRepository;
import com.marcilio.authapi.service.impl.IMyToken;
import com.marcilio.authapi.utils.EnconderPassword;
import org.springframework.stereotype.Service;

@Service
public class TokenServiceImpl implements IMyToken {
    private UserRepository userRepository;
    private EnconderPassword enconder;

    public TokenServiceImpl(UserRepository userRepository,
                            EnconderPassword enconderPassword){
        this.userRepository = userRepository;
        this.enconder = enconderPassword;
    }

    @Override
    public MyToken userLogin(UserDto userDto) {
        UserModel userModel = this.userRepository.findByEmail(userDto.getEmail()).orElseThrow(() -> new RuntimeException("User Not Found!"));
        if (this.enconder.matches(userDto.getPassword(), userModel.getPassword())){
            return TokenUtil.encoder(userModel);
        }
        throw new UnauthorizadException("Unauthorizad user!");
    }
}
