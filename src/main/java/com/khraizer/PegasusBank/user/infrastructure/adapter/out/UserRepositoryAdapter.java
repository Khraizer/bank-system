package com.khraizer.PegasusBank.user.infrastructure.adapter.out;

import com.khraizer.PegasusBank.user.domain.model.User;
import com.khraizer.PegasusBank.user.domain.port.out.UserRepository;
import com.khraizer.PegasusBank.user.infrastructure.mapper.UserMapperInfrastructure;
import com.khraizer.PegasusBank.user.infrastructure.persistence.jpa.entity.JpaRoleEntity;
import com.khraizer.PegasusBank.user.infrastructure.persistence.jpa.entity.JpaUserEntity;
import com.khraizer.PegasusBank.user.infrastructure.persistence.jpa.repository.JpaRoleSpringDataRepository;
import com.khraizer.PegasusBank.user.infrastructure.persistence.jpa.repository.JpaUserSpringDataRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserRepositoryAdapter implements UserRepository {

    private final JpaUserSpringDataRepository repository;
    private final JpaRoleSpringDataRepository roleSpringDataRepository;
    private final UserMapperInfrastructure mapper;

    public UserRepositoryAdapter(JpaUserSpringDataRepository repository, JpaRoleSpringDataRepository roleSpringDataRepository, UserMapperInfrastructure mapper) {
        this.repository = repository;
        this.roleSpringDataRepository = roleSpringDataRepository;
        this.mapper = mapper;
    }

    @Override
    public void save(User user) {
        JpaRoleEntity role = roleSpringDataRepository.findByRole("Client").get();
        JpaUserEntity userEntity = mapper.toEntity(user);
        userEntity.setRole(role);
        repository.save(userEntity);
    }

    @Override
    public User update(User user) {
        return mapper.toDomain(repository.save(mapper.toEntity(user)));
    }

    @Override
    public void delete(String userId) {
        JpaUserEntity user = repository.findByUserId(userId).get();
        repository.delete(user);
    }

    @Override
    public Optional<User> get(String userId) {
        return repository.findByUserId(userId).isPresent() ? Optional.of(mapper.toDomain(repository.findByUserId(userId).get())):Optional.empty();
    }

    @Override
    public List<User> getAll() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }
}
