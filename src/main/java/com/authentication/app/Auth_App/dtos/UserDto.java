package com.authentication.app.Auth_App.dtos;

import com.authentication.app.Auth_App.entities.Provider;
import com.authentication.app.Auth_App.entities.Role;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {

    private UUID id;
    private String email;
    private String name;
    private String password;
    private String role;
    private String image;
    private boolean enable= true;
    private Instant createdAt = Instant.now();
    private Instant updateAt = Instant.now();

//    private String gender;
//    private Address address;
    private Provider provider = Provider.LOCAL;

    private Set<RoleDto> roles = new HashSet<>();
}
