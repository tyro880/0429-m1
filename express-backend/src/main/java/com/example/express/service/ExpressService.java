package com.example.express.service;

import com.example.express.entity.Express;
import java.util.List;

public interface ExpressService {
    List<Express> getRecentExpress(int limit);
    List<Express> getMockExpressData();
}