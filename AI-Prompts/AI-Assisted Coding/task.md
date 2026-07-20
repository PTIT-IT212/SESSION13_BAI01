# DANH SÁCH TÁC VỤ PHÁT TRIỂN BACKEND (TASK LIST)
## DỰ ÁN: SMART E-SHOP (SHOP AI) - TECHNOVA

Bảng danh sách các tác vụ chi tiết được chia theo từng Sprint phát triển cụ thể. Hãy đánh dấu `[x]` khi hoàn thành để theo dõi tiến độ.

---

## SPRINT 1: Thiết lập cấu trúc & Tầng Dữ liệu (JPA & Repositories)

### 1.1. Cấu hình dự án & Thư viện
- [ ] Cập nhật `build.gradle` bổ sung thư viện Spring Data JPA, Driver kết nối MySQL và Lombok để biên dịch.
- [ ] Cập nhật cấu hình database và hibernate trong file `application-dev.properties`.

### 1.2. Phát triển các Class Entity (`com.re.Smart_E_Shop.entity`)
- [ ] **Role.java:** Khai báo trường `id` (PK) và `name` (enum/string cho ROLE_CUSTOMER, ROLE_STAFF, ROLE_MANAGER).
- [ ] **User.java:** Khai báo các trường dữ liệu người dùng, cấu hình quan hệ `@ManyToMany` sang `Role` qua bảng trung gian `user_roles`. Thiết lập `FetchType.LAZY`.
- [ ] **Product.java:** Khai báo trường tên, loại (MOBILE, LAPTOP), giá bán, số lượng tồn kho, trường `active` phục vụ xóa mềm (Soft Delete).
- [ ] **Order.java:** Khai báo thông tin đơn hàng, quan hệ `@ManyToOne` với `User`, `@OneToMany` với `OrderItem`. Thiết lập `FetchType.LAZY`.
- [ ] **OrderItem.java:** Khai báo quan hệ `@ManyToOne` với `Order` và `Product`, lưu trữ đơn giá tại thời điểm mua (`price`) và số lượng (`quantity`).
- [ ] **AuditLog.java:** Khai báo thực thể lưu log lịch sử CRUD sản phẩm (nhân viên thực hiện, loại hành động, dữ liệu cũ/mới, thời gian).

### 1.3. Thiết kế Lớp Repositories (`com.re.Smart_E_Shop.repository`)
- [ ] **UserRepository.java:** Định nghĩa truy vấn tìm User theo Email. Sử dụng `@EntityGraph` để nạp danh sách Roles đồng thời nhằm tránh lỗi **N+1 Query**.
- [ ] **RoleRepository.java:** Tìm vai trò theo tên Role.
- [ ] **ProductRepository.java:** Cung cấp tìm kiếm sản phẩm đang kinh doanh (`active = true`). Định nghĩa hàm tìm kiếm theo ID có cơ chế Khóa bi quan `@Lock(LockModeType.PESSIMISTIC_WRITE)` để giải quyết tranh chấp tồn kho khi Checkout.
- [ ] **OrderRepository.java:** Cung cấp hàm lấy lịch sử đơn hàng của người dùng, sử dụng `@EntityGraph(attributePaths = {"orderItems"})` tránh N+1 Query.
- [ ] **AuditLogRepository.java:** Lưu trữ log vết sửa đổi.

---

## SPRINT 2: Phân hệ Xác thực & Phân quyền bảo mật (Spring Security 6 & JWT)

### 2.1. Thiết lập cấu hình bảo mật (`com.re.Smart_E_Shop.config`)
- [ ] **JwtTokenProvider.java:** Xây dựng class hỗ trợ tạo mã JWT Token từ thông tin người dùng và giải mã JWT để trích xuất vai trò.
- [ ] **JwtAuthenticationFilter.java:** Aspect filter đánh chặn mọi request, kiểm tra Header `Authorization`, trích xuất JWT Token, xác thực chữ ký và lưu thông tin vào `SecurityContextHolder`.
- [ ] **SecurityConfig.java:** Cấu hình Spring Security 6, thiết lập tắt Session (Stateless), bật CORS, và phân quyền URL API:
  - `/api/v1/public/**`: Không yêu cầu đăng nhập.
  - `/api/v1/admin/products/**`: Chỉ cho phép `STAFF` hoặc `MANAGER`.
  - `/api/v1/admin/users/**` và `/api/v1/admin/revenue/**`: Chỉ cho phép `MANAGER`.

### 2.2. Xử lý Exception phân quyền chuẩn JSON (`com.re.Smart_E_Shop.exception`)
- [ ] **CustomAuthenticationEntryPoint.java:** Bắt lỗi 401 (chưa xác thực) và ghi đè response mặc định trả về cấu trúc JSON chứa mã lỗi và thông tin phản hồi chuẩn.
- [ ] **CustomAccessDeniedHandler.java:** Bắt lỗi 403 (không đủ quyền truy cập) và trả về định dạng JSON chuẩn.

### 2.3. APIs Đăng ký & Đăng nhập (`com.re.Smart_E_Shop.controller`, `service`, `dto`)
- [ ] Xây dựng các Class DTO validation dữ liệu: `RegisterRequest`, `LoginRequest`, `AuthResponse`.
- [ ] **AuthService.java:** Mã hóa mật khẩu bằng `BCryptPasswordEncoder` để tạo người dùng mới, kiểm tra đăng nhập và phát hành JWT Token.
- [ ] **AuthController.java:** Mở endpoint `/api/v1/public/auth/register` và `/api/v1/public/auth/login`.

---

## SPRINT 3: Logic nghiệp vụ cốt lõi & Cơ chế ghi vết tự động (Core Business & AOP)

### 3.1. Phân hệ Quản lý sản phẩm và Kho hàng
- [ ] **ProductDto.java:** DTO kiểm soát định dạng dữ liệu sản phẩm (validate Tên không trống, Giá > 0, Tồn kho >= 0).
- [ ] **ProductService.java:** Logic CRUD sản phẩm. 
  - Khi thực hiện xóa, cập nhật `active = false` (Soft Delete).
  - Tự động bỏ qua các sản phẩm có `active = false` khi hiển thị danh sách cho Client.
- [ ] **ProductController.java:** Định nghĩa endpoint xem sản phẩm công cộng và CRUD Admin.

### 3.2. Nghiệp vụ Giỏ hàng & Thanh toán COD an toàn
- [ ] **CheckoutRequest.java:** DTO chứa địa chỉ giao hàng và danh sách sản phẩm trong giỏ hàng (ID sản phẩm, số lượng mua).
- [ ] **OrderService.java:** Nghiệp vụ thanh toán COD đặt trong `@Transactional`:
  - Gọi Repository lấy thông tin sản phẩm với khóa ghi bi quan `PESSIMISTIC_WRITE`.
  - So sánh tồn kho thực tế, nếu không đủ sẽ quăng Exception để rollback.
  - Trừ tồn kho, lưu đơn hàng `Order` trạng thái `PENDING`, lưu `OrderItem` và tính tổng tiền đơn hàng.
- [ ] **OrderController.java:** Endpoint `/api/v1/customer/checkout` để thực hiện thanh toán.

### 3.3. Nghiệp vụ Hủy đơn hàng và Hoàn kho
- [ ] **OrderService.java:** Bổ sung phương thức `cancelOrder(Long orderId)`:
  - Kiểm tra điều kiện đơn hàng (đang ở trạng thái `PENDING`).
  - Đổi trạng thái sang `CANCELLED`.
  - Truy vấn các OrderItem, cộng trả lại số lượng mua vào tồn kho sản phẩm trong DB.

### 3.4. Hệ thống ghi vết tự động bằng AOP (Auditing Aspect)
- [ ] **AuditLogAspect.java:** Định nghĩa `@Aspect` chặn quanh các method thêm, sửa, xóa sản phẩm trong `ProductService`.
  - Thu thập thông tin User ID hiện tại từ Security Context, mốc thời gian, loại hành động.
  - Lưu bản ghi vào bảng `AUDIT_LOGS` một cách bất đồng bộ (`@Async`) để đảm bảo không làm nghẽn luồng xử lý chính.

### 3.5. Báo cáo doanh thu & Phân quyền Manager
- [ ] **AdminController.java:** Thống kê doanh thu theo khoảng thời gian và API gán quyền tĩnh (`STAFF` / `MANAGER`) cho các tài khoản nhân viên.
- [ ] **GlobalExceptionHandler.java:** Bắt các ngoại lệ Validation và Runtime Exception để phản hồi JSON đồng bộ và bảo mật thông tin.
