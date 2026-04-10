package com.nosakiforsoyo.server.model.controller;

import com.nosakiforsoyo.server.model.domain.User;
import com.nosakiforsoyo.server.model.mapper.UserMapper;
import com.nosakiforsoyo.server.model.service.UserService;
import com.nosakiforsoyo.server.model.util.JwtUtil;
import jakarta.servlet.ServletException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class LoginController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) throws ServletException, IOException {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.get("username"), request.get("password")));
        String token = jwtUtil.generateToken(authentication);

        return ResponseEntity.ok(Map.of("token", token));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> request) throws ServletException, IOException {
        String username = request.get("username");
        String password = request.get("password");
        String phone = request.get("phone");

        if (username == null || password == null || phone == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "用户或密码不能为空"));
        }
        if (userMapper.findByLoginAct(username) != null) {
            return ResponseEntity.badRequest().body(Map.of("message", "用户名已被注册"));
        }
        String encodedPassword = passwordEncoder.encode(password);
        User user = new User();
        user.setLoginAct(username);
        user.setLoginPwd(encodedPassword);
        user.setPhone(phone);
        userMapper.insert(user);
        return ResponseEntity.ok(Map.of(
                        "code"
                        , 200
                        , "message"
                        , "注册成功喵"
                )
        );
    }
}
