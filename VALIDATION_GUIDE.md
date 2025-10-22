# 🔐 Hướng Dẫn Validation - Hệ Thống Quản Lý Rạp Chiếu Phim

## ✅ Đã Hoàn Thành

### 1. Validation cho tất cả 8 DTOs
- ✅ **PhimDto**: Tên phim, thời lượng, thể loại, trạng thái
- ✅ **KhachHangDto**: Email, số điện thoại, họ tên
- ✅ **PhongChieuDto**: Tên phòng, số lượng ghế
- ✅ **GheDto**: Số ghế (format A1-Z99), loại ghế (VIP/Thường)
- ✅ **LichChieuDto**: Phim, phòng, thời gian, giá vé
- ✅ **SuatChieuDto**: Thời gian bắt đầu/kết thúc, phim, phòng
- ✅ **VeDto**: Lịch chiếu, ghế, giá vé
- ✅ **DatVeDto**: Vé, khách hàng, trạng thái

### 2. Controllers với @Valid và ResponseEntity
- ✅ Tất cả 8 controllers đã được cập nhật
- ✅ HTTP Status codes chuẩn (200, 201, 204, 400, 404, 500)
- ✅ GlobalExceptionHandler tự động xử lý lỗi validation

---

## 📝 Chi Tiết Validation Rules

### **PhimDto**
```java
tenPhim: @NotBlank, @Size(1-200) - Bắt buộc
theLoai: @NotBlank, @Size(max=100) - Bắt buộc
thoiLuong: @NotNull, @Min(1), @Max(500) - Phải từ 1-500 phút
trangThai: @Pattern("Đang chiếu|Sắp chiếu|Ngừng chiếu")
daoDien, dienVien: Optional
```

### **KhachHangDto**
```java
hoTen: @NotBlank, @Size(2-100) - Bắt buộc
email: @NotBlank, @Email - Phải là email hợp lệ
soDienThoai: @Pattern("^(0|\\+84)[0-9]{9,10}$") - VD: 0901234567
```

### **GheDto**
```java
soGhe: @Pattern("^[A-Z][0-9]{1,2}$") - VD: A1, B10, C5
loaiGhe: @Pattern("VIP|Thường") - Chỉ 2 giá trị
trangThai: @NotNull - true/false
phongId: @NotNull - Bắt buộc
```

### **PhongChieuDto**
```java
tenPhong: @NotBlank, @Size(1-50) - Bắt buộc
soLuongGhe: @NotNull, @Min(1), @Max(500) - Từ 1-500 ghế
```

### **LichChieuDto**
```java
phimId, phongId: @NotNull - Bắt buộc
thoiGianBatDau, thoiGianKetThuc: @NotNull, @Future
giaVe: @Min(1000), @Max(1000000) - Từ 1K-1M VNĐ
```

### **VeDto**
```java
lichChieuId, gheId: @NotNull - Bắt buộc
khachHangId: Nullable - Có thể null nếu chưa đặt
giaVe: @NotNull, @Min(1000), @Max(1000000)
```

### **DatVeDto**
```java
veId, khachHangId: @NotNull - Bắt buộc
trangThai: @Pattern("Đã thanh toán|Chưa thanh toán|Đã hủy")
ngayDat: @NotBlank - Bắt buộc
```

---

## 🧪 Test Validation qua Swagger UI

### Bước 1: Khởi động ứng dụng
```bash
mvn spring-boot:run
```

### Bước 2: Truy cập Swagger
```
http://localhost:8080/swagger-ui.html
```

### Bước 3: Test các trường hợp

#### ✅ **Test Case 1: Tạo Phim - Success**
**POST** `/api/phim`
```json
{
  "tenPhim": "Avengers Endgame",
  "theLoai": "Hành động, Khoa học viễn tưởng",
  "daoDien": "Anthony Russo, Joe Russo",
  "dienVien": "Robert Downey Jr., Chris Evans",
  "thoiLuong": 181,
  "ngayKhoiChieu": "2024-12-01",
  "moTa": "Phim siêu anh hùng Marvel",
  "hinhAnh": "https://example.com/avengers.jpg",
  "trangThai": "Đang chiếu"
}
```
**Expected:** `201 CREATED`

#### ❌ **Test Case 2: Tạo Phim - Validation Error**
**POST** `/api/phim`
```json
{
  "tenPhim": "",
  "theLoai": "Hành động",
  "thoiLuong": 0,
  "trangThai": "Invalid Status"
}
```
**Expected:** `400 BAD REQUEST`
```json
{
  "tenPhim": "Tên phim không được để trống",
  "thoiLuong": "Thời lượng phim phải lớn hơn 0 phút",
  "ngayKhoiChieu": "Ngày khởi chiếu không được để trống",
  "trangThai": "Trạng thái phải là: Đang chiếu, Sắp chiếu, hoặc Ngừng chiếu"
}
```

#### ✅ **Test Case 3: Tạo Khách Hàng - Success**
**POST** `/api/khach-hang`
```json
{
  "hoTen": "Nguyễn Văn A",
  "email": "nguyenvana@gmail.com",
  "soDienThoai": "0901234567"
}
```
**Expected:** `201 CREATED`

#### ❌ **Test Case 4: Tạo Khách Hàng - Email Invalid**
**POST** `/api/khach-hang`
```json
{
  "hoTen": "Nguyễn Văn A",
  "email": "invalid-email",
  "soDienThoai": "123"
}
```
**Expected:** `400 BAD REQUEST`
```json
{
  "email": "Email không hợp lệ",
  "soDienThoai": "Số điện thoại không hợp lệ (VD: 0901234567)"
}
```

#### ✅ **Test Case 5: Tạo Ghế - Success**
**POST** `/api/ghe`
```json
{
  "soGhe": "A1",
  "loaiGhe": "VIP",
  "phongId": 1,
  "trangThai": true
}
```
**Expected:** `201 CREATED`

#### ❌ **Test Case 6: Tạo Ghế - Pattern Invalid**
**POST** `/api/ghe`
```json
{
  "soGhe": "123",
  "loaiGhe": "Premium",
  "trangThai": null
}
```
**Expected:** `400 BAD REQUEST`
```json
{
  "soGhe": "Số ghế không hợp lệ (VD: A1, B10, C5)",
  "loaiGhe": "Loại ghế phải là: VIP hoặc Thường",
  "phongId": "Phòng chiếu không được để trống",
  "trangThai": "Trạng thái ghế không được để trống"
}
```

---

## 🧪 Test bằng Postman/cURL

### Test 1: Tạo Phim - Invalid Data
```bash
curl -X POST http://localhost:8080/api/phim \
  -H "Content-Type: application/json" \
  -d '{
    "tenPhim": "",
    "thoiLuong": 600
  }'
```

**Response (400 BAD REQUEST):**
```json
{
  "tenPhim": "Tên phim không được để trống",
  "theLoai": "Thể loại không được để trống",
  "thoiLuong": "Thời lượng phim không hợp lý (tối đa 500 phút)",
  "ngayKhoiChieu": "Ngày khởi chiếu không được để trống",
  "trangThai": "Trạng thái phim không được để trống"
}
```

### Test 2: Tạo Lịch Chiếu - Giá Vé Invalid
```bash
curl -X POST http://localhost:8080/api/lich-chieu \
  -H "Content-Type: application/json" \
  -d '{
    "phimId": 1,
    "phongId": 1,
    "thoiGianBatDau": "2024-12-01T19:00:00",
    "thoiGianKetThuc": "2024-12-01T21:00:00",
    "giaVe": 500
  }'
```

**Response (400 BAD REQUEST):**
```json
{
  "giaVe": "Giá vé tối thiểu 1,000 VNĐ"
}
```

---

## 📊 Tóm Tắt Kết Quả

| Thành phần | Trạng thái | Chi tiết |
|------------|-----------|----------|
| **DTOs** | ✅ 8/8 | Tất cả đã có validation |
| **Controllers** | ✅ 8/8 | @Valid + ResponseEntity |
| **Exception Handler** | ✅ | Tự động format lỗi validation |
| **HTTP Status** | ✅ | 200, 201, 204, 400, 404, 500 |
| **Error Messages** | ✅ | Tiếng Việt, dễ hiểu |

---

## 🎯 Lợi Ích

1. ✅ **Data Integrity**: Đảm bảo dữ liệu luôn hợp lệ trước khi vào database
2. ✅ **User Experience**: Thông báo lỗi rõ ràng bằng tiếng Việt
3. ✅ **Security**: Ngăn chặn SQL injection, XSS qua validation
4. ✅ **API Documentation**: Swagger tự động hiển thị validation rules
5. ✅ **Maintainability**: Dễ bảo trì và mở rộng

---

## 🔍 Kiểm Tra Nhanh

### Khởi động app và test 3 endpoint sau:

1. **GET** `http://localhost:8080/swagger-ui.html` - Swagger UI
2. **POST** `/api/phim` với data rỗng `{}` → Phải trả về 400 với danh sách lỗi
3. **POST** `/api/khach-hang` với email invalid → Phải báo "Email không hợp lệ"

Nếu cả 3 test đều pass ✅ → **Validation đang hoạt động hoàn hảo!**

---

## 📚 Tài Liệu Tham Khảo

- Jakarta Bean Validation: https://beanvalidation.org/
- Spring Boot Validation: https://spring.io/guides/gs/validating-form-input/
- Pattern Validation: https://regex101.com/

---

**Tạo bởi:** AI Assistant
**Ngày:** 2025-10-22
**Version:** 1.0


