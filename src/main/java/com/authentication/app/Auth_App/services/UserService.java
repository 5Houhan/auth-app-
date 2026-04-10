package com.authentication.app.Auth_App.services;

import com.authentication.app.Auth_App.dtos.UserDto;

public interface UserService {
//    create user
    UserDto createUser(UserDto userDto);

//    get User By using Email Id
    UserDto getUserByEmail(String email);

//    update user
    UserDto updateUser(UserDto userDto, String userId);

//    delete user by using user id
    void deleteUser(String userId);

//    get user by id
    UserDto getUserById(String userId);

//    get all user
    Iterable<UserDto> getAllUser();
}
