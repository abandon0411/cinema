# 🎬 HỆ THỐNG QUẢN LÝ RẠP CHIẾU PHIM

## 📖 **TỔNG QUAN**

Hệ thống quản lý rạp chiếu phim đầy đủ tính năng với **Spring Boot 3.5.5** và **JWT Authentication**.

### **Công nghệ sử dụng:**
- ☕ Java 21
- 🍃 Spring Boot 3.5.5
- 🔐 Spring Security + JWT
- 🗄️ MySQL Database
- 📝 Hibernate/JPA
- ✅ Jakarta Bean Validation
- 📚 Swagger/OpenAPI
- 🔨 Lombok + ModelMapper

---

## 🚀 **QUICK START**

### **1. Chuẩn bị Database**
```sql
CREATE DATABASE IF NOT EXISTS database 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;
```

### **2. Cấu hình**
Chỉnh sửa `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/database
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### **3. Chạy ứng dụng**
```bash
mvn spring-boot:run
```

### **4. Truy cập**
- **API:** http://localhost:8080/api
- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **API Docs:** http://localhost:8080/v3/api-docs

---

## 🎯 **TÍNH NĂNG**

### ✅ **Core Features:**
1. **Quản lý Phim** - Thêm, sửa, xóa, xem phim
2. **Quản lý Phòng Chiếu** - 3 phòng (Standard, VIP, IMAX)
3. **Quản lý Ghế** - 150 ghế với loại VIP/Thường
4. **Quản lý Lịch Chiếu** - Lên lịch chiếu phim
5. **Quản lý Suất Chiếu** - Chi tiết từng suất
6. **Đặt Vé** - Khách hàng đặt vé online
7. **Quản lý Khách Hàng** - Thông tin khách hàng

### ✅ **Advanced Features:**
1. **JWT Authentication** - Bảo mật với token
2. **Role-based Authorization** - 3 roles (ADMIN, STAFF, USER)
3. **Auto Pricing** - Giá VIP tự động = 1.5x giá thường
4. **Business Logic Validation:**
   - ✅ Check ghế đã đặt
   - ✅ Check thời gian chiếu không trùng phòng
   - ✅ Validate thời gian hợp lệ
5. **Transaction Management** - @Transactional cho data consistency
6. **30+ Custom Queries** - Tìm kiếm nâng cao
7. **Custom Exceptions** - Error messages tiếng Việt
8. **Sample Data** - Dữ liệu mẫu sẵn có

---

## 🔑 **TÀI KHOẢN MẪU**

Tự động load từ `data.sql`:

| Username | Password | Role | Quyền |
|----------|----------|------|-------|
| `admin` | `admin123` | ADMIN | Full quyền |
| `staff1` | `admin123` | STAFF | Quản lý phim, lịch chiếu |
| `user1` | `admin123` | USER | Đặt vé |
| `user2` | `admin123` | USER | Đặt vé |

---

## 📊 **DATABASE SCHEMA**

### **8 Tables:**
1. **users** - Tài khoản hệ thống (ADMIN, STAFF, USER)
2. **phim** - Thông tin phim
3. **phong_chieu** - Phòng chiếu
4. **ghe** - Ghế ngồi (VIP/Thường)
5. **lich_chieu** - Lịch chiếu phim
6. **suat_chieu** - Suất chiếu cụ thể
7. **ve** - Vé (liên kết ghế + lịch chiếu)
8. **dat_ve** - Đơn đặt vé
9. **khach_hang** - Khách hàng

---

## 🔐 **API ENDPOINTS**

### **Authentication (Public)**
- `POST /api/auth/register` - Đăng ký
- `POST /api/auth/login` - Đăng nhập
- `POST /api/auth/logout` - Đăng xuất

### **Phim**
- `GET /api/phim` - Xem danh sách (Public)
- `POST /api/phim` - Tạo phim (ADMIN/STAFF)
- `PUT /api/phim/{id}` - Sửa phim (ADMIN/STAFF)
- `DELETE /api/phim/{id}` - Xóa phim (ADMIN)

### **Lịch Chiếu**
- `GET /api/lich-chieu` - Xem lịch (Public)
- `POST /api/lich-chieu` - Tạo lịch (ADMIN/STAFF)
- `PUT /api/lich-chieu/{id}` - Sửa lịch (ADMIN/STAFF)
- `DELETE /api/lich-chieu/{id}` - Xóa lịch (ADMIN)

### **Vé**
- `GET /api/ve` - Xem vé (Authenticated)
- `POST /api/ve` - Đặt vé (Authenticated)
- `PUT /api/ve/{id}` - Sửa vé (ADMIN/STAFF)
- `DELETE /api/ve/{id}` - Xóa vé (ADMIN/STAFF)

**Full list:** Xem Swagger UI

---

## 🧪 **TESTING**

### **1. Test với Swagger UI**
1. Mở http://localhost:8080/swagger-ui.html
2. Click **"Authorize"**
3. Login để lấy token:
   ```json
   POST /api/auth/login
   {
     "usernameOrEmail": "admin",
     "password": "admin123"
   }
   ```
4. Copy `accessToken` từ response
5. Paste vào Authorize: `Bearer YOUR_TOKEN`
6. Test các endpoint

### **2. Test Flow - Đặt Vé**

**Bước 1: Login**
```bash
POST /api/auth/login
{
  "usernameOrEmail": "user1",
  "password": "admin123"
}
```

**Bước 2: Xem phim đang chiếu**
```bash
GET /api/phim
```

**Bước 3: Xem lịch chiếu**
```bash
GET /api/lich-chieu
```

**Bước 4: Xem ghế trống**
```bash
GET /api/ghe?phongId=1
```

**Bước 5: Đặt vé**
```bash
POST /api/ve
Headers: Authorization: Bearer YOUR_TOKEN
{
  "lichChieuId": 1,
  "gheId": 1,
  "khachHangId": 1
}
```

**Response:**
```json
{
  "id": 1,
  "lichChieuId": 1,
  "gheId": 1,
  "khachHangId": 1,
  "giaVe": 80000  // Tự động tính (VIP = 120000)
}
```

---

## 📚 **DOCUMENTATION**

### **Chi tiết từng giai đoạn:**
1. 📄 `VALIDATION_GUIDE.md` - Validation rules
2. 📄 `BUSINESS_LOGIC_GUIDE.md` - Business logic & queries
3. 📄 `AUTHENTICATION_GUIDE.md` - Authentication flow

---

## 🎯 **HIGHLIGHTS**

### ✅ **3 Giai đoạn hoàn chỉnh:**

#### **Giai đoạn 1: Validation (100%)**
- ✅ 8 DTOs với full validation
- ✅ Custom error messages tiếng Việt
- ✅ Pattern validation (email, SĐT, số ghế...)
- ✅ GlobalExceptionHandler

#### **Giai đoạn 2: Business Logic (100%)**
- ✅ 5 custom exceptions
- ✅ 30+ advanced queries
- ✅ Auto pricing (VIP = 1.5x)
- ✅ Check ghế đã đặt
- ✅ Check thời gian chiếu không trùng
- ✅ Transaction safety
- ✅ 150 ghế + 5 phim + 6 lịch chiếu mẫu

#### **Giai đoạn 3: Authentication (100%)**
- ✅ JWT authentication
- ✅ 3 roles (ADMIN, STAFF, USER)
- ✅ Role-based access control
- ✅ Password encryption (BCrypt)
- ✅ Stateless session
- ✅ 4 user accounts mẫu

---

## 🛠️ **PROJECT STRUCTURE**

```
src/
├── main/
│   ├── java/com/example/quanlyrapchieuphim/
│   │   ├── bussinessObject/
│   │   │   ├── dto/          # Data Transfer Objects
│   │   │   └── model/        # Entities (JPA)
│   │   ├── config/           # Configuration classes
│   │   ├── controller/       # REST Controllers
│   │   ├── middleware/       # Exception handlers
│   │   │   └── exception/    # Custom exceptions
│   │   ├── repository/       # JPA Repositories
│   │   ├── security/         # JWT Filter, UserDetailsService
│   │   ├── service/          # Service interfaces
│   │   │   └── Impl/         # Service implementations
│   │   └── util/             # Utility classes (JWT)
│   └── resources/
│       ├── application.properties
│       └── data.sql          # Sample data
```

---

## 📝 **BUSINESS RULES**

### **Giá Vé:**
- Ghế Thường: Giá cơ sở (VD: 80,000 VNĐ)
- Ghế VIP: Giá cơ sở x 1.5 (VD: 120,000 VNĐ)

### **Trạng Thái:**
- **Phim:** Đang chiếu, Sắp chiếu, Ngừng chiếu
- **Vé:** Đã đặt, Chưa đặt
- **Đặt vé:** Đã thanh toán, Chưa thanh toán, Đã hủy

### **Validation:**
- Thời gian bắt đầu < Thời gian kết thúc
- Không được trùng lịch chiếu trong cùng phòng
- Ghế không được đặt trùng trong cùng suất chiếu

---

## 🚀 **PRODUCTION READY**

### ✅ **Security:**
- JWT authentication
- Password encryption
- Role-based authorization
- CORS configuration

### ✅ **Performance:**
- Database indexing
- Transaction management
- Connection pooling
- Caching ready (Spring Cache)

### ✅ **Monitoring:**
- Spring Actuator
- Prometheus metrics
- Health checks

### ✅ **Documentation:**
- Swagger/OpenAPI
- Detailed guides
- Sample data
- API examples

---

## 📞 **SUPPORT**

**Issues?** Check documentation:
- `VALIDATION_GUIDE.md`
- `BUSINESS_LOGIC_GUIDE.md`
- `AUTHENTICATION_GUIDE.md`

---

## 📄 **LICENSE**

Educational Purpose - Spring Boot Demo Project

---

**Version:** 1.0.0  
**Last Updated:** 2024-10-22  
**Status:** ✅ Production Ready


