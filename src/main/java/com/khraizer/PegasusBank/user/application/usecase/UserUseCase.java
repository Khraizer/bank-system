package com.khraizer.PegasusBank.user.application.usecase;

import com.khraizer.PegasusBank.user.domain.model.User;
import com.khraizer.PegasusBank.user.domain.port.in.*;
import com.khraizer.PegasusBank.user.domain.port.out.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserUseCase implements CreateUserPort, DeleteUserPort, UpdateUserPort, SearchUserPort, GetUserPort {

    private final UserRepository repository;

    public UserUseCase(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(User user) {
        repository.save(user);
    }

    @Override
    public void delete(String userID) {
        repository.delete(userID);
    }

    @Override
    public List<User> getAll() {
        return repository.getAll();
    }

    @Override
    public Optional<User> get(String userId) {
        return repository.get(userId);
    }

    @Override
    public User update(User user) {
        return repository.update(user);
    }

}
