package com.khraizer.PegasusBank.user.infrastructure.persistence.jpa.repository;

import com.khraizer.PegasusBank.user.infrastructure.persistence.jpa.entity.JpaRoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaRoleSpringDataRepository extends JpaRepository<JpaRoleEntity, Long> {
    Optional<JpaRoleEntity> findByRole(String role);
}
