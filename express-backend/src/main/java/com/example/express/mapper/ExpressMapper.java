package com.example.express.mapper;

import com.example.express.entity.Express;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ExpressMapper {
    
    @Select("SELECT id, express_no, receiver, status, create_time FROM express ORDER BY create_time DESC LIMIT #{limit}")
    List<Express> findRecentExpress(int limit);
}