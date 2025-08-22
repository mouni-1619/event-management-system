package org.kv.auth_service.util;

import org.kv.auth_service.dto.UserDTO;
import org.kv.auth_service.entity.UserEntity;

public class MapperUtil {

    public static UserDTO toUserDTO(UserEntity user) {
        if (user == null) {
            return null;
        }
        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole(),
                user.getStatus()
        );
    }
}
