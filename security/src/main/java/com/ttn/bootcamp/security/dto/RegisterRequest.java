package com.ttn.bootcamp.security.dto;

import com.ttn.bootcamp.security.model.Role;
import lombok.Data;

@Data
public class RegisterRequest {

    private String username;
    private String password;
    private Role role;

}