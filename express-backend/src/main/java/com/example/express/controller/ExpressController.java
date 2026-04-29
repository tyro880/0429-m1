package com.example.express.controller;

import com.example.express.entity.Express;
import com.example.express.service.ExpressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/express")
public class ExpressController {
    
    @Autowired
    private ExpressService expressService;
    
    @GetMapping("/list")
    public Map<String, Object> getAllExpress() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Express> list = expressService.getAllExpress();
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
    
    @GetMapping("/{id}")
    public Map<String, Object> getExpressById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Express express = expressService.getById(id);
            if (express != null) {
                result.put("code", 200);
                result.put("message", "success");
                result.put("data", express);
            } else {
                result.put("code", 404);
                result.put("message", "快递不存在");
                result.put("data", null);
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "error: " + e.getMessage());
            result.put("data", null);
        }
        return result;
    }
    
    @PostMapping("/add")
    public Map<String, Object> addExpress(@RequestBody Express express) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = expressService.addExpress(express);
            if (success) {
                result.put("code", 200);
                result.put("message", "入库成功");
                result.put("data", null);
            } else {
                result.put("code", 400);
                result.put("message", "入库失败，快递单号可能已存在");
                result.put("data", null);
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "error: " + e.getMessage());
            result.put("data", null);
        }
        return result;
    }
    
    @PutMapping("/pickup/{id}")
    public Map<String, Object> pickupExpress(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Express existing = expressService.getById(id);
            if (existing == null) {
                result.put("code", 404);
                result.put("message", "快递不存在");
                result.put("data", null);
                return result;
            }
            
            if ("已取".equals(existing.getStatus())) {
                result.put("code", 400);
                result.put("message", "该快递已被取件");
                result.put("data", null);
                return result;
            }
            
            boolean success = expressService.updateStatus(id, "已取");
            if (success) {
                result.put("code", 200);
                result.put("message", "取件成功");
                result.put("data", null);
            } else {
                result.put("code", 400);
                result.put("message", "取件失败");
                result.put("data", null);
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "error: " + e.getMessage());
            result.put("data", null);
        }
        return result;
    }
    
    @GetMapping("/search")
    public Map<String, Object> searchExpress(
            @RequestParam(value = "keyword", required = false) String keyword) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Express> list = expressService.searchByKeyword(keyword);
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
    
    @GetMapping("/stats/today-inbound")
    public Map<String, Object> getTodayInboundCount() {
        Map<String, Object> result = new HashMap<>();
        try {
            int count = expressService.getTodayInboundCount();
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", count);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "error: " + e.getMessage());
            result.put("data", null);
        }
        return result;
    }
    
    @GetMapping("/stats/today-pickup")
    public Map<String, Object> getTodayPickupCount() {
        Map<String, Object> result = new HashMap<>();
        try {
            int count = expressService.getTodayPickupCount();
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", count);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "error: " + e.getMessage());
            result.put("data", null);
        }
        return result;
    }
    
    @GetMapping("/stats/overdue")
    public Map<String, Object> getOverdueCount() {
        Map<String, Object> result = new HashMap<>();
        try {
            int count = expressService.getOverdueCount();
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", count);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "error: " + e.getMessage());
            result.put("data", null);
        }
        return result;
    }
    
    @GetMapping("/stats/trend")
    public Map<String, Object> getLast7DaysTrend() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Map<String, Object>> trend = expressService.getLast7DaysTrend();
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", trend);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "error: " + e.getMessage());
            result.put("data", null);
        }
        return result;
    }
}