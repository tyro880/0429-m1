package com.example.express.service.impl;

import com.example.express.entity.Express;
import com.example.express.mapper.ExpressMapper;
import com.example.express.service.ExpressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExpressServiceImpl implements ExpressService {
    
    @Autowired
    private ExpressMapper expressMapper;
    
    @Override
    public List<Express> getRecentExpress(int limit) {
        return expressMapper.findRecentExpress(limit);
    }
    
    @Override
    public List<Express> getAllExpress() {
        return expressMapper.findAll();
    }
    
    @Override
    public Express getById(Long id) {
        return expressMapper.findById(id);
    }
    
    @Override
    public Express getByExpressNo(String expressNo) {
        return expressMapper.findByExpressNo(expressNo);
    }
    
    @Override
    public boolean addExpress(Express express) {
        if (express == null) {
            return false;
        }
        
        String trimmedExpressNo = express.getExpressNo() != null ? express.getExpressNo().trim() : null;
        String trimmedReceiver = express.getReceiver() != null ? express.getReceiver().trim() : null;
        
        if (!StringUtils.hasText(trimmedExpressNo) || !StringUtils.hasText(trimmedReceiver)) {
            return false;
        }
        
        express.setExpressNo(trimmedExpressNo);
        express.setReceiver(trimmedReceiver);
        
        Express existing = expressMapper.findByExpressNo(trimmedExpressNo);
        if (existing != null) {
            return false;
        }
        
        int result = expressMapper.insert(express);
        return result > 0;
    }
    
    @Override
    public boolean updateStatus(Long id, String status) {
        if (id == null || !StringUtils.hasText(status)) {
            return false;
        }
        
        Express existing = expressMapper.findById(id);
        if (existing == null) {
            return false;
        }
        
        int result = expressMapper.updateStatus(id, status);
        return result > 0;
    }
    
    @Override
    public List<Express> searchByKeyword(String keyword) {
        String trimmedKeyword = keyword != null ? keyword.trim() : null;
        if (!StringUtils.hasText(trimmedKeyword)) {
            return expressMapper.findAll();
        }
        return expressMapper.searchByKeyword(trimmedKeyword);
    }
    
    @Override
    public List<Express> getMockExpressData() {
        List<Express> list = new ArrayList<>();
        
        Express e1 = new Express();
        e1.setId(1L);
        e1.setExpressNo("SF1234567890123");
        e1.setReceiver("张三");
        e1.setStatus("待取");
        e1.setCreateTime(LocalDateTime.now().minusHours(2));
        list.add(e1);
        
        Express e2 = new Express();
        e2.setId(2L);
        e2.setExpressNo("YT9876543210987");
        e2.setReceiver("李四");
        e2.setStatus("已取");
        e2.setCreateTime(LocalDateTime.now().minusDays(1));
        list.add(e2);
        
        Express e3 = new Express();
        e3.setId(3L);
        e3.setExpressNo("JD1122334455667");
        e3.setReceiver("王五");
        e3.setStatus("待取");
        e3.setCreateTime(LocalDateTime.now().minusMinutes(30));
        list.add(e3);
        
        Express e4 = new Express();
        e4.setId(4L);
        e4.setExpressNo("ZT5566778899001");
        e4.setReceiver("赵六");
        e4.setStatus("待取");
        e4.setCreateTime(LocalDateTime.now().minusHours(5));
        list.add(e4);
        
        Express e5 = new Express();
        e5.setId(5L);
        e5.setExpressNo("EMS7788990011223");
        e5.setReceiver("孙七");
        e5.setStatus("已取");
        e5.setCreateTime(LocalDateTime.now().minusDays(2));
        list.add(e5);
        
        return list;
    }
}