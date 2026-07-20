# BÁO CÁO ĐỒ ÁN: HỆ THỐNG SMART E-SHOP (SHOP AI) - TECHNOVA
## MÔN HỌC: ỨNG DỤNG AI TRONG PHÂN TÍCH VÀ PHÁT TRIỂN HỆ THỐNG WEB SERVICE

---

## 1. Tổng quan dự án

Dự án **Smart E-Shop (Shop AI)** là hệ thống thương mại điện tử được xây dựng nhằm số hóa toàn bộ quy trình bán lẻ thiết bị điện tử (điện thoại, laptop) từ quản lý sổ sách/Excel thủ công sang hệ thống Web Service tự động hóa cho Công ty **TechNova**.

Hệ thống được phát triển theo kiến trúc **3-Tier** tách biệt:
*   **Backend:** Java Spring Boot 3.4.1 + JPA Hibernate + MySQL 8.0.
*   **Security:** Spring Security 6 + Stateless JWT Authentication.
*   **Database Locking & Concurrency:** Khóa ghi bi quan (`Pessimistic Write Lock`) chống bán vượt mức tồn kho (Race Condition).
*   **Auditing:** Aspect-Oriented Programming (AOP) để ghi log lịch sử CRUD sản phẩm bất đồng bộ.

---

## 2. Cấu trúc thư mục Đồ án (Project Directories)

Mã nguồn và tài liệu của đồ án được tổ chức và liên kết bằng đường dẫn tương đối (Relative paths) để hoạt động chính xác khi push lên GitHub:

*   📁 **[Smart-E-Shop/](./Smart-E-Shop/)** (Mã nguồn Backend Spring Boot)
    *   [build.gradle](./Smart-E-Shop/build.gradle): Khai báo thư viện (Web, JPA, Security, AOP, JWT, MySQL, Lombok).
    *   [application-dev.properties](./Smart-E-Shop/src/main/resources/application-dev.properties): Cấu hình DB MySQL và tham số JWT.
    *   [com/re/Smart_E_Shop/entity/](./Smart-E-Shop/src/main/java/com/re/Smart_E_Shop/entity/): Thư mục chứa các JPA Entities (`User`, `Role`, `Product`, `Order`, `OrderItem`, `AuditLog`).
    *   [com/re/Smart_E_Shop/repository/](./Smart-E-Shop/src/main/java/com/re/Smart_E_Shop/repository/): Thư mục chứa các Repository Interface xử lý N+1 Query và Pessimistic Locking.
    *   [com/re/Smart_E_Shop/config/](./Smart-E-Shop/src/main/java/com/re/Smart_E_Shop/config/): Lớp cấu hình Spring Security 6 và CORS.
    *   [com/re/Smart_E_Shop/aspect/](./Smart-E-Shop/src/main/java/com/re/Smart_E_Shop/aspect/): AOP Aspect ghi log bất đồng bộ.

*   📁 **[Documents/](./Documents/)** (Tài liệu đặc tả & Đề tài)
    *   **[SRS-TeckNova.md](./Documents/SRS-TeckNova.md)**: Tài liệu Đặc tả Yêu cầu Phần mềm (SRS) chuẩn IEEE 830 (chứa FR, NFR, sơ đồ Use Case, sơ đồ ERD Mermaid và kịch bản User Stories chi tiết).
    *   [DeTai.md](./Documents/DeTai.md): File yêu cầu và tiêu chí chấm điểm của Đồ án.

*   📁 **[AI-Prompts/](./AI-Prompts/)** (Nhật ký Prompting hỗ trợ phát triển)
    *   [plan.md](./AI-Prompts/AI-Assisted%20Coding/plan.md): Kế hoạch chia các Sprint phát triển backend.
    *   [task.md](./AI-Prompts/AI-Assisted%20Coding/task.md): Checklist các class cần lập trình theo từng Sprint.
    *   [prompt.md](./AI-Prompts/AI-Assisted%20Coding/prompt.md): Tổng hợp 3 câu lệnh Prompt lớn dùng để sinh code tự động cho 3 Sprint.
    *   **[README.md](./AI-Prompts/AI-Assisted%20Coding/README.md)**: Hướng dẫn chạy chi tiết và danh sách endpoint API thử nghiệm qua Postman.

---

## 3. Hướng dẫn khởi chạy nhanh Backend

### Bước 1: Thiết lập Cơ sở dữ liệu
1. Khởi động MySQL Server.
2. Tạo database tên là `db_01`.

### Bước 2: Cấu hình ứng dụng
Cập nhật thông tin kết nối database (username, password) trong file [application-dev.properties](./Smart-E-Shop/src/main/resources/application-dev.properties).

### Bước 3: Chạy ứng dụng Spring Boot
Mở terminal tại thư mục [Smart-E-Shop/](./Smart-E-Shop/) và chạy lệnh:
```bash
# Windows
./gradlew.bat bootRun --args='--spring.profiles.active=dev'

# Linux / MacOS
./gradlew bootRun --args='--spring.profiles.active=dev'
```

---

## 4. Danh sách các API cốt lõi đã hoàn thiện (RESTful APIs)

| HTTP Method | API Endpoint | Phạm vi truy cập (Role) | Chức năng nghiệp vụ |
| :--- | :--- | :--- | :--- |
| **POST** | `/api/v1/public/auth/register` | Tự do (Public) | Đăng ký tài khoản Khách hàng mới |
| **POST** | `/api/v1/public/auth/login` | Tự do (Public) | Đăng nhập nhận mã JWT Token |
| **GET** | `/api/v1/public/products` | Tự do (Public) | Xem danh sách sản phẩm điện thoại/laptop đang active |
| **GET** | `/api/v1/public/products/{id}` | Tự do (Public) | Xem thông tin chi tiết một sản phẩm đang active |
| **POST** | `/api/v1/customer/checkout` | `CUSTOMER` | Thanh toán giỏ hàng (COD) có khóa bi quan chống over-selling |
| **GET** | `/api/v1/customer/orders` | `CUSTOMER` | Xem lịch sử mua hàng của khách hàng |
| **POST** | `/api/v1/customer/orders/{id}/cancel` | `CUSTOMER` | Khách hàng tự hủy đơn hàng PENDING và hoàn tồn kho |
| **POST** | `/api/v1/admin/products` | `STAFF`, `MANAGER` | Thêm sản phẩm mới (Tự động ghi AOP Log) |
| **PUT** | `/api/v1/admin/products/{id}` | `STAFF`, `MANAGER` | Chỉnh sửa thông tin sản phẩm (Tự động ghi AOP Log) |
| **DELETE** | `/api/v1/admin/products/{id}` | `STAFF`, `MANAGER` | Xóa mềm sản phẩm bằng cách đổi active = false (Tự động ghi AOP Log) |
| **PUT** | `/api/v1/admin/users/{id}/role` | `MANAGER` | Gán vai trò `STAFF` hoặc `MANAGER` cho nhân sự |
| **GET** | `/api/v1/admin/revenue` | `MANAGER` | Xem thống kê doanh thu và dữ liệu vẽ biểu đồ |
| **POST** | `/api/v1/admin/orders/{id}/cancel` | `MANAGER` | Quản lý hủy đơn hàng bất kỳ và hoàn tồn kho |
