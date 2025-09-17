package com.khraizer.PegasusBank.user.application.handler.implementation;

import com.khraizer.PegasusBank.user.application.dto.UserRequestDto;
import com.khraizer.PegasusBank.user.application.dto.UserResponseDto;
import com.khraizer.PegasusBank.user.application.exception.UserNotFoundException;
import com.khraizer.PegasusBank.user.application.handler.input.*;
import com.khraizer.PegasusBank.user.application.mapper.UserMapperApplication;
import com.khraizer.PegasusBank.user.domain.model.User;
import com.khraizer.PegasusBank.user.domain.port.in.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserHandlerImpl implements UserHandler {

    private final PasswordEncoder passwordEncoder;
    private final CreateUserPort createUserPort;
    private final DeleteUserPort deleteUserPort;
    private final UpdateUserPort updateUserPort;
    private final SearchUserPort searchUserPort;
    private final GetUserPort getUserPort;
    private final UserMapperApplication mapper;

    public UserHandlerImpl(PasswordEncoder passwordEncoder, CreateUserPort createUserPort, DeleteUserPort deleteUserPort, UpdateUserPort updateUserPort, SearchUserPort searchUserPort, GetUserPort getUserPort, UserMapperApplication mapper) {
        this.passwordEncoder = passwordEncoder;
        this.createUserPort = createUserPort;
        this.deleteUserPort = deleteUserPort;
        this.updateUserPort = updateUserPort;
        this.searchUserPort = searchUserPort;
        this.getUserPort = getUserPort;
        this.mapper = mapper;
    }

    @Override
    public void save(UserRequestDto dto) {
        UUID uuid = UUID.randomUUID();
        String passwordHash = passwordEncoder.encode(dto.password());
        User user = mapper.toModel(dto, uuid, passwordHash);
        createUserPort.save(user);
    }

    @Override
    public void delete(String userID) {
        deleteUserPort.delete(userID);
    }

    @Override
    public List<User> getAll() {
        return getUserPort.getAll();
    }

    @Override
    public Optional<UserResponseDto> get(String userId) {
        Optional<User> user = searchUserPort.get(userId);
        if (user.isPresent()){
            UserResponseDto dto = mapper.toDto(user.get());
            return Optional.of(dto);
        }else{
            throw new UserNotFoundException();
        }
    }

    @Override
    public UserResponseDto update(UserRequestDto dto) {
        User existingUser = searchUserPort.get(dto.userId()).get();
        return mapper.toDto(updateUserPort.update(mapper.toUpdateUser(dto, existingUser)));
    }
}
