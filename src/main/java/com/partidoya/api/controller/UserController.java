package com.partidoya.api.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.partidoya.api.service.UserService;

import com.partidoya.api.dto.req.UserProfileReq;
import com.partidoya.api.dto.res.UserProfileRes;

import com.partidoya.api.model.Usuario;
import com.partidoya.api.mapper.UserMapper;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping("/profile")
    public ResponseEntity<UserProfileRes> get() {

        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        UserProfileRes res = userService.getProfile(user.getId());
        return ResponseEntity.ok(res);
    }

    @PostMapping("/profile")
    public ResponseEntity<Map<String, String>> Update(@RequestBody UserProfileReq profile) {

        System.out.println("Updating profile");
        Usuario user = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        System.out.println("Updating profile" + user.getUsername());
        System.out.println("Updating profile" + profile);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Profile updated successfully");
        userService.updateUserProfile(user.getId(), profile);
        return ResponseEntity.ok(response);
    }
}
