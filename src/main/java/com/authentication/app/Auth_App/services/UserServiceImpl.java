package com.authentication.app.Auth_App.services;

import com.authentication.app.Auth_App.dtos.UserDto;
import com.authentication.app.Auth_App.entities.Provider;
import com.authentication.app.Auth_App.entities.User;
import com.authentication.app.Auth_App.exceptions.ResourceNotFoundException;
import com.authentication.app.Auth_App.helper.UserHelper;
import com.authentication.app.Auth_App.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.id.uuid.Helper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

import static com.authentication.app.Auth_App.helper.UserHelper.parselUUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    @Override
    @Transactional
    public UserDto createUser(UserDto userDto) {
        if (userDto.getEmail() == null || userDto.getEmail().isBlank()){
            throw new IllegalArgumentException("Email is Required");
        }
        if (userRepository.existsByEmail(userDto.getEmail())){
            throw new IllegalArgumentException("Email is already exists");
        }
//        agr extra checks hai to put kr skte hai yhaa

        User user = modelMapper.map(userDto, User.class);
        user.setProvider(userDto.getProvider() != null ? userDto.getProvider() : Provider.LOCAL);
//        yha role asine krna bki hai bad me krna hai-----------
        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }


//    get user by using email
    @Override
    public UserDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found with given Id"));
        return modelMapper.map(user, UserDto.class);
    }

//    update user by using userId
    @Override
    public UserDto updateUser(UserDto userDto, String userId) {
        UUID uuid = parselUUID(userId);
        User existingUser = userRepository.findById(uuid).orElseThrow(() -> new ResourceNotFoundException("User Not Found given Id "));
//        is project me email Id chnge nahi kr rha hu
        if (userDto.getName() != null) existingUser.setName(userDto.getName());
        if (userDto.getImage() != null) existingUser.setImage(userDto.getImage());
        if (userDto.getProvider() != null) existingUser.setProvider(userDto.getProvider());
//        bad me chnge krna hai pswd ka logic...
        if (userDto.getPassword() != null) existingUser.setPassword(userDto.getPassword());
        existingUser.setEnable(userDto.isEnable());
        existingUser.setUpdateAt(Instant.now());

        User updatedUser = userRepository.save(existingUser);
        return modelMapper.map(updatedUser, UserDto.class);
    }

//    delete user by using userId
    @Override
    public void deleteUser(String userId) {
        UUID uid = UserHelper.parselUUID(userId);
        User user = userRepository.findById(uid).orElseThrow(() -> new ResourceNotFoundException("User not found with given Id"));

        userRepository.delete(user);
    }

//    get user by using userId
    @Override
    public UserDto getUserById(String userId) {
        UUID uuid = parselUUID(userId);
        User user = userRepository.findById(uuid).orElseThrow(() -> new ResourceNotFoundException("User Not Found given Id "));
        return modelMapper.map(user, UserDto.class);
    }

//    get all user
    @Override
    @Transactional
    public Iterable<UserDto> getAllUser() {
        return userRepository.findAll().stream().map(user -> modelMapper.map(user, UserDto.class)).toList();
    }
}
