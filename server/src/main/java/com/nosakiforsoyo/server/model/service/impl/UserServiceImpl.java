package com.nosakiforsoyo.server.model.service.impl;

import com.nosakiforsoyo.server.model.domain.User;
import com.nosakiforsoyo.server.model.mapper.UserMapper;
import com.nosakiforsoyo.server.model.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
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
            // 如果用户不存在，抛出异常，Spring Security 会捕获并处理
            throw new UsernameNotFoundException("用户不存在");
        }

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getLoginAct())
                .password(user.getLoginPwd())
                .authorities(new SimpleGrantedAuthority("ROLE_USER")) // 这里简单写死，实际应从数据库查权限
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(false)
                .build();
    }
}
