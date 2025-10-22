-- Script để reset database - Chạy trong MySQL
USE database;

-- Xóa tất cả data cũ
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE dat_ve;
TRUNCATE TABLE ve;
TRUNCATE TABLE lich_chieu;
TRUNCATE TABLE ghe;
TRUNCATE TABLE phong_chieu;
TRUNCATE TABLE phim;
TRUNCATE TABLE khach_hang;
TRUNCATE TABLE users;
SET FOREIGN_KEY_CHECKS = 1;

-- Backend sẽ tự động chạy data.sql để insert lại


