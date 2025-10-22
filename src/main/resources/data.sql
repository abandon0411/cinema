-- ============================================
-- SCRIPT INSERT DỮ LIỆU MẪU - RẠP CHIẾU PHIM
-- ============================================

-- XÓA DỮ LIỆU CŨ (nếu có) - để tránh duplicate key error
SET FOREIGN_KEY_CHECKS = 0;
DELETE FROM dat_ve;
DELETE FROM ve;
DELETE FROM lich_chieu;
DELETE FROM ghe;
DELETE FROM phong_chieu;
DELETE FROM phim;
DELETE FROM khach_hang;
DELETE FROM users;
SET FOREIGN_KEY_CHECKS = 1;

-- 1. PHÒNG CHIẾU (3 phòng)
INSERT INTO phong_chieu (id, ten_phong, so_luong_ghe) VALUES
(1, 'Phòng 1 - Standard', 50),
(2, 'Phòng 2 - VIP', 40),
(3, 'Phòng 3 - IMAX', 60);

-- 2. GHẾ CHO PHÒNG 1 (50 ghế: A1-A10, B1-B10, C1-C10, D1-D10, E1-E10)
-- Hàng A, B = Thường
INSERT INTO ghe (id, so_ghe, loai_ghe, trang_thai, phong_id) VALUES
-- Hàng A (10 ghế Thường)
(1, 'A1', 'Thường', true, 1),
(2, 'A2', 'Thường', true, 1),
(3, 'A3', 'Thường', true, 1),
(4, 'A4', 'Thường', true, 1),
(5, 'A5', 'Thường', true, 1),
(6, 'A6', 'Thường', true, 1),
(7, 'A7', 'Thường', true, 1),
(8, 'A8', 'Thường', true, 1),
(9, 'A9', 'Thường', true, 1),
(10, 'A10', 'Thường', true, 1),

-- Hàng B (10 ghế Thường)
(11, 'B1', 'Thường', true, 1),
(12, 'B2', 'Thường', true, 1),
(13, 'B3', 'Thường', true, 1),
(14, 'B4', 'Thường', true, 1),
(15, 'B5', 'Thường', true, 1),
(16, 'B6', 'Thường', true, 1),
(17, 'B7', 'Thường', true, 1),
(18, 'B8', 'Thường', true, 1),
(19, 'B9', 'Thường', true, 1),
(20, 'B10', 'Thường', true, 1),

-- Hàng C, D, E = VIP (30 ghế)
(21, 'C1', 'VIP', true, 1),
(22, 'C2', 'VIP', true, 1),
(23, 'C3', 'VIP', true, 1),
(24, 'C4', 'VIP', true, 1),
(25, 'C5', 'VIP', true, 1),
(26, 'C6', 'VIP', true, 1),
(27, 'C7', 'VIP', true, 1),
(28, 'C8', 'VIP', true, 1),
(29, 'C9', 'VIP', true, 1),
(30, 'C10', 'VIP', true, 1),

(31, 'D1', 'VIP', true, 1),
(32, 'D2', 'VIP', true, 1),
(33, 'D3', 'VIP', true, 1),
(34, 'D4', 'VIP', true, 1),
(35, 'D5', 'VIP', true, 1),
(36, 'D6', 'VIP', true, 1),
(37, 'D7', 'VIP', true, 1),
(38, 'D8', 'VIP', true, 1),
(39, 'D9', 'VIP', true, 1),
(40, 'D10', 'VIP', true, 1),

(41, 'E1', 'VIP', true, 1),
(42, 'E2', 'VIP', true, 1),
(43, 'E3', 'VIP', true, 1),
(44, 'E4', 'VIP', true, 1),
(45, 'E5', 'VIP', true, 1),
(46, 'E6', 'VIP', true, 1),
(47, 'E7', 'VIP', true, 1),
(48, 'E8', 'VIP', true, 1),
(49, 'E9', 'VIP', true, 1),
(50, 'E10', 'VIP', true, 1);

-- 3. GHẾ CHO PHÒNG 2 (40 ghế VIP: A1-A10, B1-B10, C1-C10, D1-D10)
INSERT INTO ghe (id, so_ghe, loai_ghe, trang_thai, phong_id) VALUES
(51, 'A1', 'VIP', true, 2),
(52, 'A2', 'VIP', true, 2),
(53, 'A3', 'VIP', true, 2),
(54, 'A4', 'VIP', true, 2),
(55, 'A5', 'VIP', true, 2),
(56, 'A6', 'VIP', true, 2),
(57, 'A7', 'VIP', true, 2),
(58, 'A8', 'VIP', true, 2),
(59, 'A9', 'VIP', true, 2),
(60, 'A10', 'VIP', true, 2),

(61, 'B1', 'VIP', true, 2),
(62, 'B2', 'VIP', true, 2),
(63, 'B3', 'VIP', true, 2),
(64, 'B4', 'VIP', true, 2),
(65, 'B5', 'VIP', true, 2),
(66, 'B6', 'VIP', true, 2),
(67, 'B7', 'VIP', true, 2),
(68, 'B8', 'VIP', true, 2),
(69, 'B9', 'VIP', true, 2),
(70, 'B10', 'VIP', true, 2),

(71, 'C1', 'VIP', true, 2),
(72, 'C2', 'VIP', true, 2),
(73, 'C3', 'VIP', true, 2),
(74, 'C4', 'VIP', true, 2),
(75, 'C5', 'VIP', true, 2),
(76, 'C6', 'VIP', true, 2),
(77, 'C7', 'VIP', true, 2),
(78, 'C8', 'VIP', true, 2),
(79, 'C9', 'VIP', true, 2),
(80, 'C10', 'VIP', true, 2),

(81, 'D1', 'VIP', true, 2),
(82, 'D2', 'VIP', true, 2),
(83, 'D3', 'VIP', true, 2),
(84, 'D4', 'VIP', true, 2),
(85, 'D5', 'VIP', true, 2),
(86, 'D6', 'VIP', true, 2),
(87, 'D7', 'VIP', true, 2),
(88, 'D8', 'VIP', true, 2),
(89, 'D9', 'VIP', true, 2),
(90, 'D10', 'VIP', true, 2);

-- 4. GHẾ CHO PHÒNG 3 (60 ghế: A1-A10, B1-B10, C1-C10, D1-D10, E1-E10, F1-F10)
INSERT INTO ghe (id, so_ghe, loai_ghe, trang_thai, phong_id) VALUES
-- 30 ghế Thường (A, B, C)
(91, 'A1', 'Thường', true, 3),
(92, 'A2', 'Thường', true, 3),
(93, 'A3', 'Thường', true, 3),
(94, 'A4', 'Thường', true, 3),
(95, 'A5', 'Thường', true, 3),
(96, 'A6', 'Thường', true, 3),
(97, 'A7', 'Thường', true, 3),
(98, 'A8', 'Thường', true, 3),
(99, 'A9', 'Thường', true, 3),
(100, 'A10', 'Thường', true, 3),

(101, 'B1', 'Thường', true, 3),
(102, 'B2', 'Thường', true, 3),
(103, 'B3', 'Thường', true, 3),
(104, 'B4', 'Thường', true, 3),
(105, 'B5', 'Thường', true, 3),
(106, 'B6', 'Thường', true, 3),
(107, 'B7', 'Thường', true, 3),
(108, 'B8', 'Thường', true, 3),
(109, 'B9', 'Thường', true, 3),
(110, 'B10', 'Thường', true, 3),

(111, 'C1', 'Thường', true, 3),
(112, 'C2', 'Thường', true, 3),
(113, 'C3', 'Thường', true, 3),
(114, 'C4', 'Thường', true, 3),
(115, 'C5', 'Thường', true, 3),
(116, 'C6', 'Thường', true, 3),
(117, 'C7', 'Thường', true, 3),
(118, 'C8', 'Thường', true, 3),
(119, 'C9', 'Thường', true, 3),
(120, 'C10', 'Thường', true, 3),

-- 30 ghế VIP (D, E, F)
(121, 'D1', 'VIP', true, 3),
(122, 'D2', 'VIP', true, 3),
(123, 'D3', 'VIP', true, 3),
(124, 'D4', 'VIP', true, 3),
(125, 'D5', 'VIP', true, 3),
(126, 'D6', 'VIP', true, 3),
(127, 'D7', 'VIP', true, 3),
(128, 'D8', 'VIP', true, 3),
(129, 'D9', 'VIP', true, 3),
(130, 'D10', 'VIP', true, 3),

(131, 'E1', 'VIP', true, 3),
(132, 'E2', 'VIP', true, 3),
(133, 'E3', 'VIP', true, 3),
(134, 'E4', 'VIP', true, 3),
(135, 'E5', 'VIP', true, 3),
(136, 'E6', 'VIP', true, 3),
(137, 'E7', 'VIP', true, 3),
(138, 'E8', 'VIP', true, 3),
(139, 'E9', 'VIP', true, 3),
(140, 'E10', 'VIP', true, 3),

(141, 'F1', 'VIP', true, 3),
(142, 'F2', 'VIP', true, 3),
(143, 'F3', 'VIP', true, 3),
(144, 'F4', 'VIP', true, 3),
(145, 'F5', 'VIP', true, 3),
(146, 'F6', 'VIP', true, 3),
(147, 'F7', 'VIP', true, 3),
(148, 'F8', 'VIP', true, 3),
(149, 'F9', 'VIP', true, 3),
(150, 'F10', 'VIP', true, 3);

-- 5. PHIM (5 phim mẫu)
INSERT INTO phim (id, ten_phim, the_loai, dao_dien, dien_vien, thoi_luong, ngay_khoi_chieu, mo_ta, hinh_anh, trang_thai) VALUES
(1, 'Avengers: Endgame', 'Hành động, Khoa học viễn tưởng', 'Anthony Russo, Joe Russo', 'Robert Downey Jr., Chris Evans, Mark Ruffalo', 181, '2024-12-01', 'Sau sự kiện hủy diệt của Thanos, các Avengers tập hợp lần cuối để hoàn tác hành động của hắn và khôi phục trật tự vũ trụ.', 'https://example.com/avengers.jpg', 'Đang chiếu'),

(2, 'The Batman', 'Hành động, Trinh thám', 'Matt Reeves', 'Robert Pattinson, Zoë Kravitz, Paul Dano', 176, '2024-12-05', 'Trong năm thứ hai đấu tranh với tội phạm, Batman khám phá tham nhũng ở Gotham City và kết nối với quá khứ gia đình Wayne.', 'https://example.com/batman.jpg', 'Đang chiếu'),

(3, 'Spider-Man: No Way Home', 'Hành động, Phiêu lưu', 'Jon Watts', 'Tom Holland, Zendaya, Benedict Cumberbatch', 148, '2024-12-10', 'Peter Parker phải đối mặt với hậu quả khi danh tính Spider-Man bị lộ và nhờ Doctor Strange giúp đỡ.', 'https://example.com/spiderman.jpg', 'Sắp chiếu'),

(4, 'Oppenheimer', 'Tiểu sử, Lịch sử', 'Christopher Nolan', 'Cillian Murphy, Emily Blunt, Matt Damon', 180, '2024-12-15', 'Câu chuyện về J. Robert Oppenheimer, nhà vật lý lý thuyết người đứng đầu phòng thí nghiệm Los Alamos trong Dự án Manhattan.', 'https://example.com/oppenheimer.jpg', 'Sắp chiếu'),

(5, 'Barbie', 'Hài, Phiêu lưu', 'Greta Gerwig', 'Margot Robbie, Ryan Gosling', 114, '2024-11-01', 'Barbie và Ken có một ngày tuyệt vời trong thế giới đầy màu sắc của Barbieland. Tuy nhiên, khi họ có cơ hội đến thế giới thực...', 'https://example.com/barbie.jpg', 'Ngừng chiếu');

-- 6. USERS - Tài khoản hệ thống (ADMIN, STAFF, USER)
-- Password: "admin123" - đã mã hóa BCrypt
-- BCrypt Hash: $2a$10$DOwJn6VPPXY4TR7L7Qy4F.6BuHQG5Gv8SnXhKKQYYqGGBv0nHcHDW
INSERT INTO users (id, username, email, password, ho_ten, so_dien_thoai, role, enabled, created_at, updated_at) VALUES
(1, 'admin', 'admin@cinema.com', '$2a$10$DOwJn6VPPXY4TR7L7Qy4F.6BuHQG5Gv8SnXhKKQYYqGGBv0nHcHDW', 'Admin System', '0900000001', 'ADMIN', true, NOW(), NOW()),
(2, 'staff1', 'staff1@cinema.com', '$2a$10$DOwJn6VPPXY4TR7L7Qy4F.6BuHQG5Gv8SnXhKKQYYqGGBv0nHcHDW', 'Nhân viên 1', '0900000002', 'STAFF', true, NOW(), NOW()),
(3, 'user1', 'user1@gmail.com', '$2a$10$DOwJn6VPPXY4TR7L7Qy4F.6BuHQG5Gv8SnXhKKQYYqGGBv0nHcHDW', 'Nguyễn Văn A', '0901234567', 'USER', true, NOW(), NOW()),
(4, 'user2', 'user2@gmail.com', '$2a$10$DOwJn6VPPXY4TR7L7Qy4F.6BuHQG5Gv8SnXhKKQYYqGGBv0nHcHDW', 'Trần Thị B', '0912345678', 'USER', true, NOW(), NOW());

-- 7. KHÁCH HÀNG (5 khách hàng mẫu)
INSERT INTO khach_hang (id, ho_ten, email, so_dien_thoai) VALUES
(1, 'Nguyễn Văn A', 'nguyenvana@gmail.com', '0901234567'),
(2, 'Trần Thị B', 'tranthib@gmail.com', '0912345678'),
(3, 'Lê Văn C', 'levanc@gmail.com', '0923456789'),
(4, 'Phạm Thị D', 'phamthid@gmail.com', '0934567890'),
(5, 'Hoàng Văn E', 'hoangvane@gmail.com', '0945678901');

-- 8. LỊCH CHIẾU (6 lịch chiếu mẫu)
INSERT INTO lich_chieu (id, phim_id, phong_id, thoi_gian_bat_dau, thoi_gian_ket_thuc, gia_ve) VALUES
-- Avengers - Phòng 1
(1, 1, 1, '2024-12-01 14:00:00', '2024-12-01 17:00:00', 80000),
(2, 1, 1, '2024-12-01 19:00:00', '2024-12-01 22:00:00', 100000),

-- The Batman - Phòng 2 (VIP)
(3, 2, 2, '2024-12-05 15:00:00', '2024-12-05 18:00:00', 150000),
(4, 2, 2, '2024-12-05 20:00:00', '2024-12-05 23:00:00', 180000),

-- Spider-Man - Phòng 3
(5, 3, 3, '2024-12-10 16:00:00', '2024-12-10 18:30:00', 90000),
(6, 3, 3, '2024-12-10 21:00:00', '2024-12-10 23:30:00', 110000);

-- ============================================
-- NOTE: 
-- - Vé sẽ được tạo tự động khi khách hàng đặt qua API
-- - Giá vé VIP = Giá cơ sở x 1.5 (tự động tính trong code)
-- - Tổng: 3 phòng, 150 ghế, 5 phim, 4 users, 5 khách hàng, 6 lịch chiếu
-- 
-- TÀI KHOẢN TEST:
-- - Username: admin / Password: admin123 (ADMIN - full quyền)
-- - Username: staff1 / Password: admin123 (STAFF - quản lý phim, lịch)
-- - Username: user1 / Password: admin123 (USER - đặt vé)
-- ============================================

