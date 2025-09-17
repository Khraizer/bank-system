package com.khraizer.PegasusBank.user.domain.port.in;

import com.khraizer.PegasusBank.user.domain.model.User;

public interface CreateUserPort {
    void save(User user);
}
