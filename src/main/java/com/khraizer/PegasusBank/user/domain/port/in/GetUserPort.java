package com.khraizer.PegasusBank.user.domain.port.in;

import com.khraizer.PegasusBank.user.domain.model.User;

import java.util.List;

public interface GetUserPort {
    List<User> getAll();
}
