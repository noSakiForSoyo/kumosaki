package com.nosakiforsoyo.server.model.service.impl;

import com.nosakiforsoyo.server.model.config.sercurity.securityUser;
import com.nosakiforsoyo.server.model.domain.User;
import com.nosakiforsoyo.server.model.dto.UserDTO;
import com.nosakiforsoyo.server.model.mapper.UserMapper;
import com.nosakiforsoyo.server.model.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService,UserDetailsService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userMapper.findByLoginAct(username);

        if (user == null) {
            throw new UsernameNotFoundException("用户不存在");
        }

        return new securityUser(user);
    }
    @Override
    public UserDTO updateById(User user){
        userMapper.updateByPrimaryKey(user);
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setName(user.getName());
        userDTO.setUserAvatar(user.getUserAvatar());
        userDTO.setCreateTime(user.getCreateTime());
        return userDTO;
    }
}
