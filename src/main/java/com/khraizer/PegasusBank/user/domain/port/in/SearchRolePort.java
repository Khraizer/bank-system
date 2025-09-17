package com.khraizer.PegasusBank.user.domain.port.in;

import com.khraizer.PegasusBank.user.domain.model.Role;

import java.util.Optional;

public interface SearchRolePort {
    Optional<Role> search(String role);
}
