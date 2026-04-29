package com.example.express.service;

import com.example.express.entity.Express;
import java.util.List;
import java.util.Map;

public interface ExpressService {
    
    List<Express> getRecentExpress(int limit);
    
    List<Express> getAllExpress();
    
    Express getById(Long id);
    
    Express getByExpressNo(String expressNo);
    
    boolean addExpress(Express express);
    
    boolean updateStatus(Long id, String status);
    
    List<Express> searchByKeyword(String keyword);
    
    List<Express> getMockExpressData();
    
    int getTodayInboundCount();
    
    int getTodayPickupCount();
    
    int getOverdueCount();
    
    List<Map<String, Object>> getLast7DaysTrend();
    
    int updateOverdueExpressStatus();
}