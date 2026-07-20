# DANH SÁCH PROMPT HỖ TRỢ LẬP TRÌNH (AI PROMPTS)
## DỰ ÁN: SMART E-SHOP (SHOP AI) - TECHNOVA

Tài liệu này chứa các câu Prompt đã được tối ưu hóa theo kỹ thuật **Prompt Engineering** (đầy đủ Bối cảnh, Vai trò, Chỉ dẫn và Ràng buộc). Bạn có thể copy-paste trực tiếp từng câu lệnh này vào các AI Assistant (như Gemini, ChatGPT, Claude) để sinh mã nguồn Spring Boot cho từng Sprint tương ứng.

---

## PROMPT 1: Phát triển Lớp Dữ liệu (Sprint 1)

```
[Role & Context]
Bạn là một Technical Architect chuyên nghiệp về Java Spring Boot và JPA/Hibernate. Tôi đang xây dựng Backend API cho dự án "Smart E-Shop" của công ty TechNova bán lẻ thiết bị điện tử. Database sử dụng MySQL. Package chính là com.re.Smart_E_Shop.

[Task]
Hãy sinh toàn bộ mã nguồn Java cho lớp Dữ liệu (JPA Entities và Spring Data JPA Repositories) dựa trên các yêu cầu nghiệp vụ và cấu trúc bảng sau:

1. Thiết kế các Entity Class (lưu tại package com.re.Smart_E_Shop.entity):
   - Role: Gồm id (PK, bigint, auto-increment), name (String, ví dụ: ROLE_CUSTOMER, ROLE_STAFF, ROLE_MANAGER).
   - User: Gồm id (PK), username (String), password (String, mã hóa BCrypt), email (String, unique), active (boolean). Có quan hệ nhiều-nhiều (@ManyToMany) với Role thông qua bảng trung gian "user_roles". Thiết lập FetchType.LAZY.
   - Product: Gồm id (PK), name (String), category (String, ví dụ: MOBILE, LAPTOP), price (double), stock (int), active (boolean, mặc định true, dùng để xóa mềm).
   - Order: Gồm id (PK), user (quan hệ @ManyToOne với User, FetchType.LAZY), orderDate (LocalDateTime), totalAmount (double), status (String, ví dụ: PENDING, CONFIRMED, DELIVERED, CANCELLED), shippingAddress (String), paymentMethod (String, COD). Có quan hệ một-nhiều (@OneToMany) với OrderItem, FetchType.LAZY.
   - OrderItem: Gồm id (PK), order (quan hệ @ManyToOne với Order, FetchType.LAZY), product (quan hệ @ManyToOne với Product, FetchType.LAZY), quantity (int), price (double).
   - AuditLog: Gồm id (PK), userId (Long, ID nhân viên), actionType (String, CREATE/UPDATE/DELETE), entityName (String, ví dụ: PRODUCTS), entityId (Long), oldValue (text, định dạng JSON), newValue (text, định dạng JSON), actionTime (LocalDateTime).

2. Thiết kế các Repository Interface (lưu tại package com.re.Smart_E_Shop.repository):
   - UserRepository: Tìm User theo email. BẮT BUỘC dùng annotation @EntityGraph(attributePaths = {"roles"}) để nạp trước danh sách Role cùng lúc, triệt tiêu lỗi N+1 Query.
   - ProductRepository: Tìm các sản phẩm có active = true. Định nghĩa hàm findProductByIdForUpdate(Long id) sử dụng @Lock(LockModeType.PESSIMISTIC_WRITE) để khóa ghi sản phẩm trong quá trình thanh toán, giải quyết tranh chấp tồn kho dưới tải trọng cao.
   - OrderRepository: Truy vấn lịch sử đơn hàng của người dùng, sử dụng @EntityGraph(attributePaths = {"orderItems"}) để tránh lỗi N+1 Query khi đọc danh sách item.
   - RoleRepository, AuditLogRepository: Các hàm CRUD cơ bản.

[Constraints & Requirements]
- Sử dụng Java 21, Spring Boot 3.x/4.x.
- Sử dụng Lombok (@Data, @NoArgsConstructor, @AllArgsConstructor, @Builder) để giảm thiểu mã boilerplate code.
- Áp dụng chú thích JPA chuẩn (@Entity, @Table, @Id, @GeneratedValue, @ManyToOne, @ManyToMany, @OneToMany, @JoinTable, @JoinColumn).
- Giữ documentation rõ ràng bằng các comment tiếng Việt. Chỉ sinh mã nguồn Java chính xác, không viết lan man giải thích lý thuyết.
```

---

## PROMPT 2: Thiết lập Spring Security 6 & JWT (Sprint 2)

```
[Role & Context]
Bạn là một Chuyên gia Bảo mật thông tin (Security Engineer) có kinh nghiệm sâu sắc về Spring Security 6 và kiến trúc Stateless JWT trong Java. Tôi đã có các Entity User và Role từ Sprint 1. Package chính là com.re.Smart_E_Shop.

[Task]
Hãy sinh mã nguồn hoàn chỉnh cho luồng Đăng ký, Đăng nhập và phân quyền API tĩnh sử dụng Spring Security 6 và JWT:

1. Xây dựng các lớp cấu hình và JWT (lưu tại package com.re.Smart_E_Shop.config & security):
   - JwtTokenProvider: Có hàm tạo token JWT (từ Authentication), giải mã token lấy username và danh sách vai trò (roles), và hàm validate token (kiểm tra hạn dùng và chữ ký).
   - JwtAuthenticationFilter: extends OncePerRequestFilter, lấy token từ header "Authorization: Bearer <Token>", xác thực token qua JwtTokenProvider, gán thông tin xác thực vào SecurityContextHolder.
   - SecurityConfig: Cấu hình Spring Security 6.x. Vô hiệu hóa Session (SessionCreationPolicy.STATELESS), bật CORS, tắt CSRF. Thiết lập đường dẫn bảo mật:
     + "/api/v1/public/**": Truy cập tự do (không cần đăng nhập).
     + "/api/v1/admin/products/**": Chỉ vai trò STAFF hoặc MANAGER mới có quyền.
     + "/api/v1/admin/users/**" và "/api/v1/admin/revenue/**": Chỉ vai trò MANAGER mới có quyền.
     + Thêm JwtAuthenticationFilter vào trước UsernamePasswordAuthenticationFilter.

2. Cấu hình xử lý Exception phân quyền chuẩn JSON (lưu tại package com.re.Smart_E_Shop.exception):
   - Viết CustomAuthenticationEntryPoint (implements AuthenticationEntryPoint) để xử lý lỗi 401 Unauthorized. Ghi đè response trả về cấu trúc JSON: {"status": 401, "error": "Unauthorized", "message": "Bạn cần đăng nhập để truy cập tài nguyên này", "timestamp": "..."}.
   - Viết CustomAccessDeniedHandler (implements AccessDeniedHandler) để xử lý lỗi 403 Forbidden. Trả về cấu trúc JSON: {"status": 403, "error": "Forbidden", "message": "Bạn không có quyền truy cập tài nguyên này", "timestamp": "..."}.

3. Viết APIs Đăng ký & Đăng nhập (lưu tại controller, service, dto):
   - Các Class DTO: RegisterRequest (validate Email không được trống, mật khẩu dài tối thiểu 8 ký tự), LoginRequest, AuthResponse (trả về token và thông tin user).
   - AuthService: Mã hóa mật khẩu đăng ký bằng BCryptPasswordEncoder. Thực hiện login xác thực và sinh Token.
   - AuthController: Endpoint /api/v1/public/auth/register và /api/v1/public/auth/login.

[Constraints]
- Sử dụng Spring Security 6 và thư viện jjwt (io.jsonwebtoken:jjwt-api:0.13.0 trở lên).
- Trả về cấu trúc lỗi dạng JSON chuẩn, không hiển thị trang HTML lỗi mặc định của Spring Boot.
- Viết code sạch, rõ ràng, có giải thích comment tiếng Việt.
```

---

## PROMPT 3: Hiện thực hóa Core API, AOP Audit và Concurrency Lock (Sprint 3)

```
[Role & Context]
Bạn là một Senior Backend Engineer kiêm Database Architect. Tôi đang ở Sprint 3 của dự án Smart E-Shop. Tôi cần hiện thực hóa logic nghiệp vụ cốt lõi, bảo vệ tranh chấp tồn kho và tự động ghi log vết bằng AOP. Package chính là com.re.Smart_E_Shop.

[Task]
Hãy sinh toàn bộ mã nguồn Java cho các lớp Service và Controller sau:

1. Quản lý sản phẩm & Xóa mềm (package controller, service, dto):
   - DTO validation: ProductDto (Tên không được trống, Giá phải > 0, Tồn kho phải >= 0).
   - ProductService & ProductController: CRUD sản phẩm. 
     + Khi XÓA, chỉ cập nhật active = false (Xóa mềm - Soft Delete) và lưu lại DB.
     + Các API xem sản phẩm công khai chỉ trả về sản phẩm có active = true.
     + Các API quản trị CRUD sản phẩm yêu cầu bảo mật với quyền STAFF hoặc MANAGER.

2. Đặt hàng và Thanh toán COD với Khóa bi quan chống bán vượt mức (Over-selling):
   - CheckoutRequest: DTO chứa địa chỉ giao hàng và danh sách OrderItemRequest (productId, quantity).
   - OrderService: Có hàm checkout(CheckoutRequest, UserDetails) đặt trong @Transactional:
     + Lấy thông tin sản phẩm từ ProductRepository bằng hàm findProductByIdForUpdate(Long id) có sử dụng @Lock(LockModeType.PESSIMISTIC_WRITE) để khóa dòng dữ liệu.
     + Kiểm tra số lượng tồn kho (stock) của sản phẩm có đáp ứng được số lượng mua không. Nếu không đủ, quăng ngoại lệ CustomException("Sản phẩm đã hết hàng hoặc không đủ tồn kho") để rollback hoàn toàn transaction.
     + Nếu đủ, trừ số lượng tồn kho trong DB, tạo đơn hàng Orders (status = 'PENDING', paymentMethod = 'COD'), tạo các OrderItems và lưu vào DB.
   - OrderController: Endpoint /api/v1/customer/checkout (chỉ cho vai trò CUSTOMER truy cập).

3. Nghiệp vụ Hủy đơn hàng và Hoàn kho:
   - OrderService.cancelOrder(Long orderId): Tìm đơn hàng, kiểm tra nếu trạng thái là PENDING thì cập nhật trạng thái đơn thành CANCELLED. Sau đó, duyệt danh sách OrderItems, cộng trả số lượng mua vào trường stock của sản phẩm tương ứng trong DB.

4. Ghi vết tự động bằng AOP Aspect (package aspect):
   - Định nghĩa Class AuditLogAspect có chú thích @Aspect và @Component.
   - Sử dụng @Around chặn các method thêm, sửa, xóa sản phẩm trong ProductService.
   - Thu thập thông tin: ID nhân viên thực hiện (lấy từ Security Context), loại hành động (CREATE/UPDATE/DELETE), thời gian.
   - Ghi bản ghi vào bảng AuditLog thông qua AuditLogRepository một cách bất đồng bộ (sử dụng @Async và cấu hình bật @EnableAsync ở ứng dụng) để không làm nghẽn luồng xử lý CRUD của nhân viên.

5. Cấp quyền nhân viên & Thống kê doanh thu (Manager Only):
   - API /api/v1/admin/users/{id}/role: Cho phép Manager gán vai trò STAFF hoặc MANAGER cho tài khoản nhân viên.
   - API /api/v1/admin/revenue: Manager xem tổng doanh thu và biểu đồ doanh thu theo khoảng thời gian được gửi lên qua param.
   - GlobalExceptionHandler: Xử lý ngoại lệ Validation (MethodArgumentNotValidException) và CustomException để trả về JSON chuẩn.

[Constraints]
- Mã nguồn viết bằng Java 21, sử dụng Lombok.
- Logic kiểm soát đồng thời (Pessimistic Locking) phải được thiết lập rõ ràng ở tầng Repository và gọi trong Service có Transaction để triệt tiêu lỗi bán vượt mức tồn kho.
- Viết code rõ ràng, chú thích tiếng Việt đầy đủ.
```
