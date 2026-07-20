# KẾ HOẠCH PHÁT TRIỂN BACKEND (SPRINT PLAN)
## DỰ ÁN: SMART E-SHOP (SHOP AI) - TECHNOVA

Kiến trúc phát triển được tổ chức theo mô hình **Layered Architecture (MVC)** chuẩn với 3 Sprint phát triển độc lập, đảm bảo tính tuần tự và giải quyết triệt để các yêu cầu kỹ thuật đặc thù (Bảo mật JWT, Xử lý N+1 Query, Khóa tranh chấp Concurrency, AOP Log và Soft Delete).

---

## 1. Cấu trúc Package đề xuất (Project Packaging)

Toàn bộ mã nguồn Java của backend sẽ được đặt trong package `com.re.Smart_E_Shop` và phân tách như sau:

```
com.re.Smart_E_Shop
├── config            # Cấu hình Spring Security, JWT, CORS, AOP
├── controller        # Định nghĩa các REST Controller (API Endpoints)
├── dto               # Data Transfer Objects (Request/Response validation)
├── entity            # Các JPA Entities ánh xạ Cơ sở dữ liệu
├── exception         # Xử lý Exception tập trung (Global Exception Handler)
├── repository        # Giao tiếp Cơ sở dữ liệu (Spring Data JPA Repositories)
├── service           # Xử lý Logic nghiệp vụ (Business Services)
└── aspect            # Định nghĩa Aspect cho AOP Audit Log
```

---

## 2. Kế hoạch chia các Sprint phát triển

```mermaid
gantt
    title Kế hoạch Sprint phát triển Smart E-Shop
    dateFormat  YYYY-MM-DD
    section Sprint 1
    Khởi tạo project & Cấu hình DB        :active, s1_1, 2026-07-16, 2d
    Thiết kế JPA Entities & Repositories   :s1_2, after s1_1, 3d
    section Sprint 2
    Tích hợp Spring Security 6 & JWT      :s2_1, after s1_2, 3d
    Đăng ký/Đăng nhập & RBAC Endpoints   :s2_2, after s2_1, 2d
    Custom 401/403 Exception Handler     :s2_3, after s2_2, 1d
    section Sprint 3
    CRUD Products & Soft Delete           :s3_1, after s2_3, 2d
    Checkout COD & Concurrency Lock       :s3_2, after s3_1, 2d
    AOP Audit Logging & Async Log         :s3_3, after s3_2, 2d
    Thống kê doanh thu (Manager Only)    :s3_4, after s3_3, 1d
```

### SPRINT 1: Khởi tạo và Thiết kế Lớp dữ liệu (JPA & Database)
*   **Mục tiêu:** Cài đặt dự án, cấu hình kết nối database MySQL, thiết kế toàn bộ các Class Entity khớp với ERD và cài đặt Repository chống lỗi hiệu năng **N+1 Query**.
*   **Các thực thể JPA:** `User`, `Role`, `Product`, `Order`, `OrderItem`, `AuditLog`.
*   **Kỹ thuật cốt lõi:**
    *   Sử dụng `FetchType.LAZY` cho tất cả các quan hệ `@ManyToMany` (User - Role), `@OneToMany` (Order - OrderItem).
    *   Áp dụng `@EntityGraph` hoặc `JOIN FETCH` trong lớp Repository để tải dữ liệu quan hệ tối ưu chỉ trong 1 câu query duy nhất khi cần thiết.

### SPRINT 2: Xác thực và Bảo mật phân quyền (Spring Security 6 & JWT)
*   **Mục tiêu:** Thiết lập luồng bảo mật dựa trên Token, phân quyền tĩnh chặt chẽ theo 3 vai trò (`CUSTOMER`, `STAFF`, `MANAGER`), và xử lý lỗi xác thực chuẩn JSON.
*   **Kỹ thuật cốt lõi:**
    *   Cấu hình `SecurityFilterChain` không trạng thái (Stateless Session) dùng Spring Security 6.
    *   Tích hợp bộ lọc JWT (`JwtAuthenticationFilter`) kiểm tra chữ ký token trong header `Authorization`.
    *   Cung cấp API Đăng ký (mã hóa mật khẩu bằng `BCryptPasswordEncoder`) và Đăng nhập (trả về JWT).
    *   Viết custom class implements `AuthenticationEntryPoint` và `AccessDeniedHandler` để chuyển hướng lỗi 401 và 403 thành định dạng JSON chuẩn.

### SPRINT 3: Logic nghiệp vụ cốt lõi, Khóa Concurrency và AOP Logging
*   **Mục tiêu:** Hoàn thiện các nghiệp vụ bán hàng, quản lý kho, thống kê doanh thu và ghi log hệ thống tự động.
*   **Kỹ thuật cốt lõi:**
    *   **Soft Delete:** Cập nhật trường `active = false` khi xóa sản phẩm và tự động lọc các sản phẩm bị xóa mềm bằng annotation `@Where(clause = "active = true")` hoặc lọc thủ công ở Service.
    *   **Tránh Over-selling (Bán vượt mức):** Sử dụng khóa ghi bi quan `@Lock(LockModeType.PESSIMISTIC_WRITE)` tại Repository trong Transaction thanh toán để khóa dòng bản ghi sản phẩm khi đang trừ tồn kho, triệt tiêu lỗi Race Condition.
    *   **AOP Audit Log:** Viết Aspect chặn các phương thức thay đổi sản phẩm tại `ProductService` và ghi vết thao tác vào cơ sở dữ liệu.

---

## 3. Cấu hình Môi trường ứng dụng

Bảng cấu hình các tham số chạy trong `application-dev.properties`:

| Tham số cấu hình | Giá trị cấu hình ví dụ | Ý nghĩa |
| :--- | :--- | :--- |
| `spring.datasource.url` | `jdbc:mysql://localhost:3306/db_01?createDatabaseIfNotExist=true` | Chuỗi kết nối Database |
| `spring.datasource.username` | `root` | Username MySQL |
| `spring.datasource.password` | `310306` | Password MySQL |
| `spring.jpa.hibernate.ddl-auto` | `update` | Tự động tạo/cập nhật bảng từ thực thể |
| `jwt.secret` | *[Chuỗi base64 có độ dài từ 256-bit]* | Khóa bí mật dùng ký JWT |
| `jwt.expiration` | `3600000` | Thời gian sống của JWT (1 giờ = 3,600,000 ms) |
