package com.smartcampus.controller;

import com.smartcampus.common.Result;
import com.smartcampus.entity.User;
import com.smartcampus.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private IUserService userService;

    @PostMapping("/login")
    public Result<Map<String, String>> login(@RequestBody User user) {
        String token = userService.login(user.getUsername(), user.getPassword());
        if (token != null) {
            Map<String, String> data = new HashMap<>();
            data.put("token", token);
            return Result.success(data);
        }
        return Result.error("Invalid username or password");
    }
}
