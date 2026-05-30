-- 新增 5 位醫師資料
-- 預設密碼皆為 pass1234
INSERT OR IGNORE INTO doctor (doctor_id, name, department, specialty, password_hash) VALUES 
('D001', '王大明', '內科', '一般內科、感冒', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a'),
('D002', '李小華', '外科', '一般外科、清創', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a'),
('D003', '林志明', '小兒科', '兒童保健、疫苗', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a'),
('D004', '陳怡君', '眼科', '視力檢查、白內障', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a'),
('D005', '張建國', '牙科', '洗牙、根管治療', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a');

-- 新增 3 位病患資料
-- 注意：欄位名稱需對應你 Patient Entity 中的 @Column 設定 (預設為變數的駝峰轉底線)
INSERT OR IGNORE INTO patient (chart_no, name, gender, birth_date, phone) VALUES 
('TEST00001', '王大明', '男', '1990-01-01', '0912-345-678'),
('TEST00002', '林小美', '女', '1995-05-15', '0988-777-666'),
('TEST00003', '張阿水', '男', '1985-10-20', '0933-111-222');

-- 新增 3 筆掛號資料
-- 狀態預設為 BOOKED
INSERT OR IGNORE INTO appointment (appt_id, chart_no, doctor_id, appt_date, time_slot, status) VALUES 
(1, 'TEST00001', 'D001', '2026-05-01', '上午', 'BOOKED'),
(2, 'TEST00002', 'D002', '2026-05-02', '下午', 'BOOKED'),
(3, 'TEST00003', 'D003', '2026-05-03', '晚上', 'BOOKED');
