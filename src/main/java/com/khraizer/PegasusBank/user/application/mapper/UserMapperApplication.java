package com.khraizer.PegasusBank.user.application.mapper;

import com.khraizer.PegasusBank.user.application.dto.UserRequestDto;
import com.khraizer.PegasusBank.user.application.dto.UserResponseDto;
import com.khraizer.PegasusBank.user.domain.model.Role;
import com.khraizer.PegasusBank.user.domain.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.UUID;

@Mapper(componentModel = "spring", imports = {Role.class})
public interface UserMapperApplication {
    @Mapping(target = "role", expression = "java(dto.role().equalsIgnoreCase(\"Admin\") ? Role.Admin : Role.Client)")
    @Mapping(target = "id", source = "uuid")
    @Mapping(target = "password", source = "password")
    User toModel(UserRequestDto dto, UUID uuid, String password);

    @Mapping(target = "id", source = "user.id")
    @Mapping(target = "userId", source = "user.userId")
    @Mapping(target = "password", source = "user.password")
    @Mapping(target = "role", source = "user.role")
    @Mapping(target = "firstName", source = "dto.firstName")
    @Mapping(target = "lastName", source = "dto.lastName")
    @Mapping(target = "email", source = "dto.email")
    User toUpdateUser(UserRequestDto dto, User user);
    @Mapping(target = "role", expression = "java(user.getRole().name())")
    UserResponseDto toDto(User user);
}
