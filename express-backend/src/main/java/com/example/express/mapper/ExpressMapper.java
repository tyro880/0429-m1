package com.example.express.mapper;

import com.example.express.entity.Express;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ExpressMapper {
    
    List<Express> findRecentExpress(@Param("limit") int limit);
    
    List<Express> findAll();
    
    Express findById(@Param("id") Long id);
    
    Express findByExpressNo(@Param("expressNo") String expressNo);
    
    int insert(Express express);
    
    int updateStatus(@Param("id") Long id, @Param("status") String status);
    
    List<Express> searchByKeyword(@Param("keyword") String keyword);
}