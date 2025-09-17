package com.khraizer.PegasusBank.user.infrastructure.mapper;

import com.khraizer.PegasusBank.user.domain.model.Role;
import com.khraizer.PegasusBank.user.domain.model.User;
import com.khraizer.PegasusBank.user.infrastructure.persistence.jpa.entity.JpaRoleEntity;
import com.khraizer.PegasusBank.user.infrastructure.persistence.jpa.entity.JpaUserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", imports = {JpaRoleEntity.class, Role.class})
public interface UserMapperInfrastructure {
    @Mapping(target = "role",  expression = "java(entity.getRole().getRole().equalsIgnoreCase(\"Admin\") ? Role.Admin : Role.Client)")
    User toDomain(JpaUserEntity entity);
    @Mapping(target = "role", expression = "java(new JpaRoleEntity(null, user.getRole().name()))")
    JpaUserEntity toEntity(User user);
}
