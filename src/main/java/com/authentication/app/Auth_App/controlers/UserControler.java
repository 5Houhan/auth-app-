package com.authentication.app.Auth_App.controlers;

import com.authentication.app.Auth_App.dtos.UserDto;
import com.authentication.app.Auth_App.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@AllArgsConstructor
public class UserControler {

    private final UserService userService;

    //    create user api
    @PostMapping
    ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userDto));
    }

    //    get user api
    @GetMapping
    ResponseEntity<Iterable<UserDto>> getAllUser() {
        return ResponseEntity.ok(userService.getAllUser());
    }

    //    get user by using email id
    @GetMapping("/email/{email}")
    ResponseEntity<UserDto> getUserByEmail(@PathVariable String email) {
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }

    //    delee user by using userId
    @DeleteMapping("/delete/{userId}")
        public void deleteUser(@PathVariable String userId){
            userService.deleteUser(userId);
        }

//        update user by using user Id
    @PutMapping("/update/{userId}")
    public ResponseEntity<UserDto> updateUser(@RequestBody UserDto userDto, @PathVariable String userId){
        return ResponseEntity.ok(userService.updateUser(userDto, userId));
    }
}