package com.khraizer.PegasusBank.user.domain.port.out;

import com.khraizer.PegasusBank.user.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    void save(User user);
    User update(User user);
    void delete(String userId);
    Optional<User> get(String userId);
    List<User> getAll();
}
