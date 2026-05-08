package com.nosakiforsoyo.server.model.controller;

import com.nosakiforsoyo.server.model.domain.User;
import com.nosakiforsoyo.server.model.dto.UserDTO;
import com.nosakiforsoyo.server.model.result.Result;
import com.nosakiforsoyo.server.model.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping("/profile")
    public Result<User> profile(HttpServletRequest request) {
        User user = (User) request.getAttribute("user");
        return Result.ok(user);
    }
    @PutMapping("/profile")
    public Result<String> updateProfile(@RequestBody UserDTO userDTO, HttpServletRequest request) {
        User user = (User) request.getAttribute("user");
        user.setName(userDTO.getName());
        user.setUserAvatar(userDTO.getUserAvatar());
        userService.updateById(user);
        return Result.ok("更新成功");
    }
}
