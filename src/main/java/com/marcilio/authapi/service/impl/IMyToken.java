package com.marcilio.authapi.service.impl;

import com.marcilio.authapi.config.token.MyToken;
import com.marcilio.authapi.dto.request.UserDto;

public interface IMyToken {
    public MyToken userLogin(UserDto userDto);
}
