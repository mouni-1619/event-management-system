package org.kv.auth_service.dao;

import org.kv.auth_service.entity.UserEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserDao {
    Optional<UserEntity> findByEmail(String email);
    Optional<UserEntity> findByPhone(String phone);
    UserEntity save(UserEntity user);
    List<UserEntity> getAllUsers();
    Optional<UserEntity> getUserById(Long id);
    boolean emailIsExist(String email);
}
