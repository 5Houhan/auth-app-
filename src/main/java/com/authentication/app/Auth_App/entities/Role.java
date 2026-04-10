package com.authentication.app.Auth_App.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "user_roles")
public class Role {

    @Id
    private UUID id = UUID.randomUUID();

//    admin/user/guest
    @Column(unique = true, nullable = false)
    private String name;
}
