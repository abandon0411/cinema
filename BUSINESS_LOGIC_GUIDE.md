# 🎬 GIAI ĐOẠN 2: BUSINESS LOGIC - HOÀN THÀNH ✅

## 📊 **TỔNG KẾT NHỮNG GÌ ĐÃ LÀM**

### ✅ **1. Custom Exceptions (5 exceptions mới)**
| Exception | Mục đích | HTTP Status |
|-----------|----------|-------------|
| `GheDaDatException` | Ghế đã được đặt bởi người khác | 400 |
| `SuatChieuDayException` | Suất chiếu hết ghế | 400 |
| `ThoiGianChieuTrungException` | Thời gian chiếu trùng trong phòng | 409 |
| `ThoiGianKhongHopLeException` | Thời gian bắt đầu >= kết thúc | 400 |
| `DuplicateException` | Dữ liệu bị trùng (email, SĐT...) | 409 |

### ✅ **2. Advanced Queries (30+ queries mới)**

#### **VeRepository**
```java
// Kiểm tra ghế đã đặt chưa
boolean existsByLichChieuAndGheAndDaDat(Long lichChieuId, Long gheId);

// Đếm số ghế đã đặt
long countGheDaDatByLichChieu(Long lichChieuId);

// Tìm vé theo khách hàng
List<Ve> findByKhachHang(KhachHang khachHang);
```

#### **GheRepository**
```java
// Kiểm tra ghế tồn tại
boolean existsByPhongAndSoGhe(Long phongId, String soGhe);

// Đếm ghế theo loại
long countByPhongAndLoai(Long phongId, String loaiGhe);

// Tìm ghế theo phòng và loại
List<Ghe> findByPhongChieuAndLoaiGhe(PhongChieu phongChieu, String loaiGhe);
```

#### **LichChieuRepository**
```java
// Kiểm tra thời gian chiếu trùng
boolean existsThoiGianTrung(Long phongId, LocalDateTime batDau, LocalDateTime ketThuc);

// Tìm lịch chiếu theo phim và thời gian
List<LichChieu> findByPhimAndThoiGian(Long phimId, LocalDateTime tuNgay, LocalDateTime denNgay);
```

#### **PhimRepository**
```java
// Tìm phim đang chiếu
List<Phim> findByTrangThai(String trangThai);

// Tìm phim theo thể loại
List<Phim> findByTheLoaiContaining(String theLoai);

// Tìm phim hiện tại (đang + sắp chiếu)
List<Phim> findPhimHienTai();
```

#### **KhachHangRepository**
```java
// Kiểm tra email/SĐT trùng
boolean existsByEmail(String email);
boolean existsBySoDienThoai(String soDienThoai);

// Tìm theo tên
List<KhachHang> findByHoTenContainingIgnoreCase(String hoTen);
```

### ✅ **3. Business Logic - VeServiceImpl**

**Khi tạo vé:**
1. ✅ Kiểm tra lịch chiếu tồn tại
2. ✅ Kiểm tra ghế tồn tại
3. ✅ Kiểm tra ghế có khả dụng (trangThai = true)
4. ✅ Kiểm tra ghế đã được đặt chưa
5. ✅ **Tính giá vé tự động**: VIP = 1.5x giá thường
6. ✅ Tạo vé với trạng thái phù hợp

**Code Sample:**
```java
// Tính giá vé tự động
private double calculateGiaVe(Double giaCoSo, String loaiGhe) {
    if ("VIP".equalsIgnoreCase(loaiGhe)) {
        return giaCoSo * 1.5;  // VIP đắt hơn 50%
    }
    return giaCoSo;
}
```

### ✅ **4. Business Logic - LichChieuServiceImpl**

**Khi tạo/update lịch chiếu:**
1. ✅ Validate thời gian: bắt đầu < kết thúc
2. ✅ Kiểm tra phim, phòng tồn tại
3. ✅ **Kiểm tra thời gian chiếu KHÔNG trùng** trong cùng phòng
4. ✅ Transaction safety với `@Transactional`

**Logic Check Trùng:**
```sql
-- Kiểm tra overlap thời gian
WHERE phong_id = :phongId 
AND ((thoiGianBatDau < :thoiGianKetThuc 
     AND thoiGianKetThuc > :thoiGianBatDau))
```

### ✅ **5. Dữ Liệu Mẫu SQL**

**File:** `src/main/resources/data.sql`

**Tổng dữ liệu:**
- ✅ **3 phòng chiếu** (Standard, VIP, IMAX)
- ✅ **150 ghế** (50 ghế/phòng 1, 40 ghế/phòng 2, 60 ghế/phòng 3)
- ✅ **5 phim** (Avengers, Batman, Spider-Man, Oppenheimer, Barbie)
- ✅ **5 khách hàng** mẫu
- ✅ **6 lịch chiếu** (2 suất/phim cho 3 phim)

**Cấu trúc ghế:**
```
Phòng 1 (50 ghế):
- Hàng A, B: Thường (20 ghế)
- Hàng C, D, E: VIP (30 ghế)

Phòng 2 (40 ghế VIP):
- Tất cả ghế đều VIP

Phòng 3 (60 ghế IMAX):
- Hàng A, B, C: Thường (30 ghế)
- Hàng D, E, F: VIP (30 ghế)
```

---

## 🚀 **CÁCH SỬ DỤNG**

### **Bước 1: Chuẩn bị Database**

```sql
-- Tạo database
CREATE DATABASE IF NOT EXISTS database 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

USE database;
```

### **Bước 2: Khởi động ứng dụng**

```bash
mvn spring-boot:run
```

**Khi app khởi động:**
1. ✅ Hibernate tự tạo tables (ddl-auto=update)
2. ✅ Tự động chạy `data.sql` insert dữ liệu mẫu
3. ✅ Sẵn sàng test API

### **Bước 3: Truy cập Swagger**

```
http://localhost:8080/swagger-ui.html
```

---

## 🧪 **TEST BUSINESS LOGIC**

### **Test 1: Đặt Vé - Success**

**POST** `/api/ve`
```json
{
  "lichChieuId": 1,
  "gheId": 1,
  "khachHangId": 1
}
```

**Expected Response (201):**
```json
{
  "id": 1,
  "lichChieuId": 1,
  "gheId": 1,
  "khachHangId": 1,
  "giaVe": 80000
}
```

**✅ Business Logic đã hoạt động:**
- Ghế A1 là ghế "Thường" → Giá = 80,000 (giá cơ sở)
- Trạng thái vé = "Đã đặt"

---

### **Test 2: Đặt Vé VIP - Giá Tự Động x1.5**

**POST** `/api/ve`
```json
{
  "lichChieuId": 1,
  "gheId": 21,
  "khachHangId": 2
}
```

**Expected Response (201):**
```json
{
  "id": 2,
  "lichChieuId": 1,
  "gheId": 21,
  "khachHangId": 2,
  "giaVe": 120000
}
```

**✅ Business Logic:**
- Ghế C1 là ghế "VIP"
- Giá cơ sở = 80,000
- **Giá VIP = 80,000 x 1.5 = 120,000** ✅

---

### **Test 3: Đặt Ghế Đã Đặt - Error**

**POST** `/api/ve` (đặt lại ghế 1)
```json
{
  "lichChieuId": 1,
  "gheId": 1,
  "khachHangId": 3
}
```

**Expected Response (400):**
```json
{
  "message": "Ghế A1 đã được đặt. Vui lòng chọn ghế khác!",
  "statusCode": 400,
  "timestamp": "2024-12-01T10:30:00",
  "error": "Ghế đã được đặt"
}
```

**✅ Business Logic:**
- Kiểm tra ghế đã đặt chưa trước khi tạo vé
- Throw `GheDaDatException`

---

### **Test 4: Tạo Lịch Chiếu Trùng Thời Gian - Error**

**POST** `/api/lich-chieu`
```json
{
  "phimId": 2,
  "phongId": 1,
  "thoiGianBatDau": "2024-12-01T15:00:00",
  "thoiGianKetThuc": "2024-12-01T18:00:00",
  "giaVe": 90000
}
```

**Expected Response (409):**
```json
{
  "message": "Phòng Phòng 1 - Standard đã có lịch chiếu trùng thời gian!",
  "statusCode": 409,
  "timestamp": "2024-12-01T10:35:00",
  "error": "Thời gian chiếu bị trùng"
}
```

**✅ Business Logic:**
- Phòng 1 đã có lịch 14:00-17:00
- Lịch mới 15:00-18:00 → Overlap!
- Throw `ThoiGianChieuTrungException`

---

### **Test 5: Thời Gian Không Hợp Lệ - Error**

**POST** `/api/lich-chieu`
```json
{
  "phimId": 4,
  "phongId": 2,
  "thoiGianBatDau": "2024-12-15T20:00:00",
  "thoiGianKetThuc": "2024-12-15T18:00:00",
  "giaVe": 100000
}
```

**Expected Response (400):**
```json
{
  "message": "Thời gian kết thúc phải sau thời gian bắt đầu!",
  "statusCode": 400,
  "timestamp": "2024-12-01T10:40:00",
  "error": "Thời gian không hợp lệ"
}
```

**✅ Business Logic:**
- Validate thời gian bắt đầu < kết thúc
- Throw `ThoiGianKhongHopLeException`

---

### **Test 6: Query Tìm Phim Đang Chiếu**

**GET** `/api/phim?trangThai=Đang chiếu`

**Expected:**
```json
[
  {
    "id": 1,
    "tenPhim": "Avengers: Endgame",
    "trangThai": "Đang chiếu",
    ...
  },
  {
    "id": 2,
    "tenPhim": "The Batman",
    "trangThai": "Đang chiếu",
    ...
  }
]
```

---

## 📈 **KẾT QUẢ GIAI ĐOẠN 2**

| Thành phần | Số lượng | Status |
|------------|----------|--------|
| **Custom Exceptions** | 5 | ✅ |
| **Advanced Queries** | 30+ | ✅ |
| **Business Logic** | 2 Services | ✅ |
| **Auto Pricing** | VIP = 1.5x | ✅ |
| **Validation** | Time overlap, Duplicate seat | ✅ |
| **Sample Data** | 150 ghế, 5 phim, 6 lịch | ✅ |
| **Transaction Safety** | @Transactional | ✅ |

---

## 🎯 **TÍNH NĂNG BUSINESS LOGIC**

### ✅ **Đã Có:**
1. ✅ Kiểm tra ghế đã đặt
2. ✅ Tính giá vé tự động (VIP = 1.5x)
3. ✅ Kiểm tra thời gian chiếu không trùng
4. ✅ Validate thời gian hợp lệ
5. ✅ Transaction safety
6. ✅ Custom exceptions với message tiếng Việt
7. ✅ Dữ liệu mẫu đầy đủ

### 🔜 **Có Thể Mở Rộng:**
1. **Lock ghế tạm thời** (5-10 phút) khi khách chọn ghế
2. **Payment integration** (VNPay, MoMo)
3. **Email xác nhận** sau khi đặt vé
4. **QR Code** cho vé điện tử
5. **Discount system** (mã giảm giá, điểm tích lũy)

---

## 🚀 **NEXT STEPS**

Bạn đã có:
- ✅ Validation đầy đủ (Giai đoạn 1)
- ✅ Business Logic hoàn chỉnh (Giai đoạn 2)

**Giai đoạn 3 - Authentication & Authorization:**
- JWT authentication
- Role-based access (ADMIN, USER, STAFF)
- Đăng ký/Đăng nhập
- Bảo vệ endpoints

Bạn muốn tiếp tục **Giai đoạn 3** không? 🚀

---

**Tạo bởi:** AI Assistant  
**Ngày:** 2024-10-22  
**Giai đoạn:** 2/3 - Business Logic ✅


