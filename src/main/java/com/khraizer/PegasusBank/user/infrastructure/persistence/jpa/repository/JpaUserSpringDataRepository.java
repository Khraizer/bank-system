package com.khraizer.PegasusBank.user.infrastructure.persistence.jpa.repository;

import com.khraizer.PegasusBank.user.infrastructure.persistence.jpa.entity.JpaUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JpaUserSpringDataRepository extends JpaRepository<JpaUserEntity, UUID> {
    Optional<JpaUserEntity> findByUserId(String userId);
}
