package com.khraizer.PegasusBank.user.application.handler.input;

import com.khraizer.PegasusBank.user.application.dto.UserRequestDto;
import com.khraizer.PegasusBank.user.application.dto.UserResponseDto;
import com.khraizer.PegasusBank.user.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserHandler {
    void save(UserRequestDto dto);
    void delete(String userID);
    List<User> getAll();
    Optional<UserResponseDto> get(String userId);
    UserResponseDto update(UserRequestDto dto);
}
