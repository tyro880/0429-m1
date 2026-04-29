package com.example.express.service;

import com.example.express.entity.Express;
import java.util.List;

public interface ExpressService {
    
    List<Express> getRecentExpress(int limit);
    
    List<Express> getAllExpress();
    
    Express getById(Long id);
    
    Express getByExpressNo(String expressNo);
    
    boolean addExpress(Express express);
    
    boolean updateStatus(Long id, String status);
    
    List<Express> searchByKeyword(String keyword);
    
    List<Express> getMockExpressData();
}