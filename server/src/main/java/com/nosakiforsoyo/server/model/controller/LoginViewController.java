package com.nosakiforsoyo.server.model.controller;

import com.nosakiforsoyo.server.model.domain.User;
import com.nosakiforsoyo.server.model.mapper.UserMapper;
import com.nosakiforsoyo.server.model.result.Result;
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
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class LoginViewController {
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
    public Result<String> login(@RequestBody Map<String, String> request) throws ServletException, IOException {
        System.out.println("login");
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.get("username"), request.get("password")));
        String token = jwtUtil.generateToken(authentication);
        Map<String, Object> map = new HashMap<>();
        map.put("user",userMapper.findByLoginAct(request.get("username")));
        return Result.ok(token);
    }

    @PostMapping("/register")
    public Result<String> register(@RequestBody Map<String, String> request) throws ServletException, IOException {
        String username = request.get("username");
        String password = request.get("password");
        String phone = request.get("phone");

        if (username == null || password == null || phone == null) {
            return Result.fail("用户或密码不能为空");//ResponseEntity.badRequest().body(Map.of("message", ""));
        }
        if (userMapper.findByLoginAct(username) != null) {
            return Result.fail("用户名已被注册");//ResponseEntity.badRequest().body(Map.of("message", "用户名已被注册"));
        }
        String encodedPassword = passwordEncoder.encode(password);
        User user = new User();
        user.setLoginAct(username);
        user.setLoginPwd(encodedPassword);
        user.setPhone(phone);
        userMapper.insert(user);
        return Result.ok();
    }

    @PostMapping("/home")
    public Result<String> home(@RequestBody Map<String, String> request) throws ServletException, IOException {
        return Result.ok();
    }
}
