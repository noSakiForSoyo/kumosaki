package com.nosakiforsoyo.server.model.service;

import com.nosakiforsoyo.server.model.domain.User;
import com.nosakiforsoyo.server.model.dto.UserDTO;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    UserDTO updateById(User user);
}
