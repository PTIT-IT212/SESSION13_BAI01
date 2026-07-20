# HƯỚNG DẪN PHÁT TRIỂN BACKEND BẰNG AI-ASSISTED CODING
## HỆ THỐNG SMART E-SHOP - TECHNOVA

Thư mục này chứa toàn bộ tài liệu hướng dẫn và các câu Prompt mẫu giúp bạn sử dụng AI để lập trình Backend Spring Boot cho dự án Smart E-Shop một cách tự động và chuẩn xác.

---

## 1. Cấu trúc thư mục tài liệu

*   `plan.md`: Kế hoạch phát triển chi tiết chia theo 3 Sprint, cấu trúc package và các giải pháp kỹ thuật cốt lõi.
*   `task.md`: Bảng danh sách các đầu việc (Todo-list) cần hoàn thành cho từng Sprint để kiểm tra tiến độ.
*   `prompt.md`: Các câu lệnh Prompt được thiết kế tối ưu để copy và gửi trực tiếp vào AI sinh code.

---

## 2. Hướng dẫn các bước thực hiện lập trình

Để phát triển mã nguồn nhanh chóng, bạn nên thực hiện theo quy trình sau:

### Bước 1: Chuẩn bị Môi trường phát triển
1. Cài đặt **Java JDK 21** và **MySQL Server 8.0**.
2. Tạo database trống tên là `db_01` trong MySQL hoặc cấu hình tự động tạo trong file `application-dev.properties`.
3. Mở dự án `Smart-E-Shop` bằng IDE (IntelliJ IDEA hoặc VS Code).

### Bước 2: Chạy Prompt Sprint 1 (Lớp Dữ liệu)
1. Cập nhật file `build.gradle` của dự án để bổ sung các dependency cần thiết:
   ```groovy
   dependencies {
       // Thêm các dependency sau nếu chưa có
       implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
       runtimeOnly 'com.mysql:mysql-connector-j'
       // ... giữ nguyên các dependency khác
   }
   ```
2. Copy nội dung **PROMPT 1** trong file [prompt.md](./prompt.md#L9) và dán vào AI Assistant (Gemini, ChatGPT hoặc Claude).
3. Copy các đoạn mã Java (Entity và Repository) được AI sinh ra và tạo các file tương ứng trong package `com.re.Smart_E_Shop.entity` và `com.re.Smart_E_Shop.repository`.
4. Đánh dấu các task đã hoàn thành trong file [task.md](./task.md#L6).

### Bước 3: Chạy Prompt Sprint 2 (Bảo mật & JWT)
1. Copy nội dung **PROMPT 2** trong file [prompt.md](./prompt.md#L41).
2. Tạo các class cấu hình bảo mật, xử lý lỗi xác thực JSON, các lớp DTO, AuthService và AuthController theo mã nguồn do AI tạo ra.
3. Đăng ký tài khoản thử nghiệm và thực hiện đăng nhập để kiểm tra xem hệ thống có trả về mã JWT Token hợp lệ hay không.

### Bước 4: Chạy Prompt Sprint 3 (N nghiệp vụ cốt lõi & AOP)
1. Copy nội dung **PROMPT 3** trong file [prompt.md](./prompt.md#L78).
2. Tạo các service, controller xử lý sản phẩm, giỏ hàng, đặt hàng thanh toán COD, thống kê doanh thu, gán quyền nhân sự và cấu hình AOP.
3. Kích hoạt tính năng bất đồng bộ bằng cách thêm chú thích `@EnableAsync` vào Class chạy chính `SmartEShopApplication.java`.

---

## 3. Hướng dẫn chạy và Kiểm thử ứng dụng Backend

Sau khi đã hoàn thiện toàn bộ mã nguồn của 3 Sprint, bạn chạy dự án theo hướng dẫn sau:

### 1. Khởi chạy Server
Trong thư mục root của dự án `Smart-E-Shop`, mở terminal và chạy lệnh:
*   **Trên Windows (Powershell):**
    ```powershell
    ./gradlew.bat bootRun --args='--spring.profiles.active=dev'
    ```
*   **Trên Linux/MacOS:**
    ```bash
    ./gradlew bootRun --args='--spring.profiles.active=dev'
    ```

### 2. Kiểm thử API qua Postman
*   **API Public (Không cần Token):**
    *   Xem sản phẩm: `GET http://localhost:8080/api/v1/public/products`
    *   Đăng ký tài khoản: `POST http://localhost:8080/api/v1/public/auth/register` (body JSON)
    *   Đăng nhập: `POST http://localhost:8080/api/v1/public/auth/login` (body JSON) -> Nhận JWT Token.
*   **API Customer (Cần JWT của Customer):**
    *   Thêm/Thanh toán đơn hàng: `POST http://localhost:8080/api/v1/customer/checkout` (Header `Authorization: Bearer <JWT_TOKEN>`).
*   **API Admin (Cần JWT của Staff/Manager):**
    *   Thêm sản phẩm mới (Staff/Manager): `POST http://localhost:8080/api/v1/admin/products`
    *   Thống kê doanh thu (Chỉ Manager): `GET http://localhost:8080/api/v1/admin/revenue?startDate=2026-07-01&endDate=2026-07-15`
    *   Cấp quyền nhân viên (Chỉ Manager): `PUT http://localhost:8080/api/v1/admin/users/{id}/role`
