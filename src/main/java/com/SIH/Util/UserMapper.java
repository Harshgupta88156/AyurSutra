package com.SIH.Util;

import com.SIH.Dto.UserDto;
import com.SIH.Entity.User;
import java.util.stream.Collectors;

public class UserMapper {

    public static UserDto toDto(User user) {
        if (user == null) return null;

        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setEmail(user.getUsername()); // map username to email field in DTO
        dto.setFullName(user.getUsername()); // if you don’t have fullName, you can use username or leave null
        dto.setPhone(null); // no phone field in entity, leave null or add one to entity

        // Map roles from Role objects to Set<String> of role names
        dto.setRoles(user.getRoles()
                .stream()
                .map(role -> role.getName()) // assuming Role has getName()
                .collect(Collectors.toSet()));

        return dto;
    }
}
