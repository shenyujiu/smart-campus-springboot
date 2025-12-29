INSERT INTO `sys_user` (`username`, `password`) VALUES ('admin', 'admin');

INSERT INTO `building` (`name`, `code`, `floor_count`, `usage_type`) VALUES 
('Library', 'LIB_001', 5, 'Education'),
('Dormitory A', 'DORM_A', 6, 'Living');

INSERT INTO `device` (`name`, `sn`, `status`, `building_id`, `room_no`) VALUES 
('Meter 101', 'SN001', 'ONLINE', 1, '101'),
('Meter 102', 'SN002', 'ONLINE', 1, '102'),
('Meter 201', 'SN003', 'OFFLINE', 2, '201');

INSERT INTO `energy_data` (`device_sn`, `voltage`, `current`, `real_power`, `total_energy`, `collect_time`) VALUES 
('SN001', 220.00, 1.50, 330.00, 100.50, NOW()),
('SN001', 220.10, 1.52, 334.55, 100.55, DATE_SUB(NOW(), INTERVAL 5 MINUTE)),
('SN001', 219.90, 1.48, 325.45, 100.60, DATE_SUB(NOW(), INTERVAL 10 MINUTE)),
('SN001', 220.05, 1.51, 332.20, 100.65, DATE_SUB(NOW(), INTERVAL 15 MINUTE)),
('SN001', 220.00, 1.50, 330.00, 100.70, DATE_SUB(NOW(), INTERVAL 20 MINUTE)),
('SN001', 220.00, 1.50, 330.00, 100.75, DATE_SUB(NOW(), INTERVAL 25 MINUTE)),
('SN001', 220.00, 1.50, 330.00, 100.80, DATE_SUB(NOW(), INTERVAL 30 MINUTE)),
('SN001', 220.00, 1.50, 330.00, 100.85, DATE_SUB(NOW(), INTERVAL 35 MINUTE)),
('SN001', 220.00, 1.50, 330.00, 100.90, DATE_SUB(NOW(), INTERVAL 40 MINUTE)),
('SN001', 220.00, 1.50, 330.00, 100.95, DATE_SUB(NOW(), INTERVAL 45 MINUTE)),
('SN002', 220.00, 2.00, 440.00, 200.00, NOW());

INSERT INTO `alarm` (`device_sn`, `alarm_type`, `alarm_value`, `detail`, `trigger_time`) VALUES 
('SN002', 'OverCurrent', '12.5A', 'Current exceeded threshold', DATE_SUB(NOW(), INTERVAL 1 HOUR));
