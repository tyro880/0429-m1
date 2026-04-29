package com.example.express.controller;

import com.example.express.entity.Express;
import com.example.express.service.ExpressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/express")
public class ExpressController {
    
    @Autowired
    private ExpressService expressService;
    
    @GetMapping("/recent")
    public Map<String, Object> getRecentExpress(
            @RequestParam(value = "limit", defaultValue = "5") int limit) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Express> list = expressService.getRecentExpress(limit);
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", list);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "error: " + e.getMessage());
            result.put("data", null);
        }
        return result;
    }
    
    @GetMapping("/mock")
    public Map<String, Object> getMockExpressData() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Express> list = expressService.getMockExpressData();
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", list);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "error: " + e.getMessage());
            result.put("data", null);
        }
        return result;
    }
}