package com.authentication.app.Auth_App.services;


import com.authentication.app.Auth_App.dtos.UserDto;

public interface AuthService {
    UserDto registerUser(UserDto userDto);
}
