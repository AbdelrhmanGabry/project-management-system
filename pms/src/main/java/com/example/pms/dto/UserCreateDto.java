package com.example.pms.dto;

import com.example.pms.model.Role;

import lombok.Data;

@Data
public class UserCreateDto {

    private String email;
    private String password;
    private Role role;

}
