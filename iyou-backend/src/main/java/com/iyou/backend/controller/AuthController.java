package com.iyou.backend.controller;

import com.iyou.backend.dto.JwtResponse;
import com.iyou.backend.dto.LoginRequest;
import com.iyou.backend.dto.RegisterRequest;
import com.iyou.backend.entity.User;
import com.iyou.backend.security.JwtTokenProvider;
import com.iyou.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(errorMsg("用户名不能为空"));
        }
        if (request.getPassword() == null || request.getPassword().trim().length() < 6) {
            return ResponseEntity.badRequest().body(errorMsg("密码不能少于6位"));
        }
        try {
            User user = userService.register(
                    request.getUsername().trim(),
                    request.getPassword().trim(),
                    request.getEmail() != null ? request.getEmail().trim() : null
            );
            String token = jwtTokenProvider.generateToken(user.getUsername(), user.getRole());
            return ResponseEntity.ok(new JwtResponse(token, user.getUsername(), user.getRole()));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(errorMsg(e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        if (request.getUsername() == null || request.getPassword() == null) {
            return ResponseEntity.badRequest().body(errorMsg("用户名和密码不能为空"));
        }
        try {
            User user = userService.findByUsername(request.getUsername());
            if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                return ResponseEntity.status(401).body(errorMsg("用户名或密码错误"));
            }
            String token = jwtTokenProvider.generateToken(user.getUsername(), user.getRole());
            return ResponseEntity.ok(new JwtResponse(token, user.getUsername(), user.getRole()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(errorMsg("用户名或密码错误"));
        }
    }

    private Map<String, String> errorMsg(String msg) {
        Map<String, String> map = new HashMap<>();
        map.put("error", msg);
        return map;
    }
}
