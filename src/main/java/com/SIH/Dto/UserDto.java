package com.SIH.Dto;


import lombok.Getter;
import lombok.Setter;

import java.util.Set;


@Getter
@Setter
public class UserDto {
    private Long id;
    private String email;
    private String fullName;
    private String phone;
    private Set<String> roles;
    // getters/setters
}

