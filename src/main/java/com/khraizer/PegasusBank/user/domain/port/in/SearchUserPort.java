package com.khraizer.PegasusBank.user.domain.port.in;

import com.khraizer.PegasusBank.user.domain.model.User;

import java.util.Optional;

public interface SearchUserPort {
    Optional<User> get(String userId);
}
