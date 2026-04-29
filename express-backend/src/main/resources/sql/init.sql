-- 创建数据库
CREATE DATABASE IF NOT EXISTS express_management DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE express_management;

-- 删除已存在的表（如果需要重建）
-- DROP TABLE IF EXISTS express;

-- 创建快递表
CREATE TABLE IF NOT EXISTS express (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    express_no VARCHAR(50) NOT NULL COMMENT '快递单号',
    receiver VARCHAR(50) NOT NULL COMMENT '收件人',
    status VARCHAR(20) DEFAULT '待取' COMMENT '状态：待取/已取',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '入库时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_express_no (express_no) COMMENT '快递单号唯一索引',
    KEY idx_receiver (receiver) COMMENT '收件人索引',
    KEY idx_status (status) COMMENT '状态索引',
    KEY idx_create_time (create_time) COMMENT '入库时间索引'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='快递表';

-- 插入测试数据
INSERT INTO express (express_no, receiver, status, create_time) VALUES
('SF202604290001', '张三', '待取', NOW()),
('YT202604290002', '李四', '已取', DATE_SUB(NOW(), INTERVAL 1 DAY)),
('JD202604290003', '王五', '待取', DATE_SUB(NOW(), INTERVAL 30 MINUTE)),
('ZT202604290004', '赵六', '待取', DATE_SUB(NOW(), INTERVAL 5 HOUR)),
('EMS202604290005', '孙七', '已取', DATE_SUB(NOW(), INTERVAL 2 DAY)),
('SF202604290006', '周八', '待取', DATE_SUB(NOW(), INTERVAL 12 HOUR));

-- 查看表结构
DESCRIBE express;

-- 查看插入的数据
SELECT * FROM express ORDER BY create_time DESC;
