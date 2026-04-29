USE express_management;

INSERT INTO express (express_no, receiver, status, create_time) VALUES
('TEST20260424001', '测试用户1', '待取', DATE_SUB(NOW(), INTERVAL 4 DAY)),
('TEST20260424002', '测试用户2', '待取', DATE_SUB(NOW(), INTERVAL 5 DAY)),
('TEST20260424003', '测试用户3', '已取', DATE_SUB(NOW(), INTERVAL 6 DAY)),
('TEST20260427001', '测试用户4', '待取', DATE_SUB(NOW(), INTERVAL 2 DAY)),
('TEST20260428001', '测试用户5', '已取', DATE_SUB(NOW(), INTERVAL 1 DAY));
