package com.example.express.controller;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    private static final Map<String, UserInfo> tokenStore = new HashMap<>();
    
    private static class UserInfo {
        String username;
        String role;
        String name;
        
        UserInfo(String username, String role, String name) {
            this.username = username;
            this.role = role;
            this.name = name;
        }
    }
    
    static {
        tokenStore.put("admin_token_001", new UserInfo("admin", "admin", "系统管理员"));
        tokenStore.put("employee_token_001", new UserInfo("user", "employee", "普通员工"));
    }
    
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> credentials) {
        Map<String, Object> result = new HashMap<>();
        
        String username = credentials.get("username");
        String password = credentials.get("password");
        
        if ("admin".equals(username) && "admin123".equals(password)) {
            String token = generateToken("admin");
            tokenStore.put(token, new UserInfo("admin", "admin", "系统管理员"));
            
            Map<String, Object> data = new HashMap<>();
            data.put("token", token);
            
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("username", "admin");
            userInfo.put("role", "admin");
            userInfo.put("name", "系统管理员");
            data.put("userInfo", userInfo);
            
            result.put("code", 200);
            result.put("message", "登录成功");
            result.put("data", data);
        } else if ("user".equals(username) && "user123".equals(password)) {
            String token = generateToken("employee");
            tokenStore.put(token, new UserInfo("user", "employee", "普通员工"));
            
            Map<String, Object> data = new HashMap<>();
            data.put("token", token);
            
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("username", "user");
            userInfo.put("role", "employee");
            userInfo.put("name", "普通员工");
            data.put("userInfo", userInfo);
            
            result.put("code", 200);
            result.put("message", "登录成功");
            result.put("data", data);
        } else {
            result.put("code", 401);
            result.put("message", "用户名或密码错误");
            result.put("data", null);
        }
        
        return result;
    }
    
    @PostMapping("/validate")
    public Map<String, Object> validateToken(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        Map<String, Object> result = new HashMap<>();
        
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            result.put("code", 401);
            result.put("message", "无效的令牌");
            result.put("data", null);
            return result;
        }
        
        String token = authHeader.substring(7);
        UserInfo userInfo = tokenStore.get(token);
        
        if (userInfo == null) {
            result.put("code", 401);
            result.put("message", "令牌已过期或无效");
            result.put("data", null);
            return result;
        }
        
        Map<String, Object> data = new HashMap<>();
        data.put("username", userInfo.username);
        data.put("role", userInfo.role);
        data.put("name", userInfo.name);
        
        result.put("code", 200);
        result.put("message", "验证成功");
        result.put("data", data);
        
        return result;
    }
    
    @PostMapping("/logout")
    public Map<String, Object> logout(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        Map<String, Object> result = new HashMap<>();
        
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            tokenStore.remove(token);
        }
        
        result.put("code", 200);
        result.put("message", "登出成功");
        result.put("data", null);
        
        return result;
    }
    
    private String generateToken(String role) {
        return "token_" + role + "_" + UUID.randomUUID().toString().replace("-", "");
    }
}
