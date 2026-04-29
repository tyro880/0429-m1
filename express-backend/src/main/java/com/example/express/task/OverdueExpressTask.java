package com.example.express.task;

import com.example.express.service.ExpressService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OverdueExpressTask {
    
    private static final Logger logger = LoggerFactory.getLogger(OverdueExpressTask.class);
    
    @Autowired
    private ExpressService expressService;
    
    @Scheduled(cron = "0 0 0 * * ?")
    public void updateOverdueExpressStatus() {
        logger.info("开始执行滞留快递状态更新定时任务...");
        try {
            int updatedCount = expressService.updateOverdueExpressStatus();
            logger.info("定时任务执行完成，共更新 {} 件快递状态为滞留", updatedCount);
        } catch (Exception e) {
            logger.error("滞留快递状态更新定时任务执行失败", e);
        }
    }
}
