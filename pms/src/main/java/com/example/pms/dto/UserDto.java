package com.example.pms.dto;

import java.util.UUID;

import com.example.pms.model.Role;

import lombok.Data;

@Data
public class UserDto {
    private UUID id;
    private String email;
    private Role role; 

}
