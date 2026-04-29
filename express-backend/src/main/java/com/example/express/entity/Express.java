package com.example.express.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Express {
    private Long id;
    private String expressNo;
    private String receiver;
    private String status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}