# TÀI LIỆU ĐẶC TẢ YÊU CẦU PHẦN MỀM (SOFTWARE REQUIREMENTS SPECIFICATION)
## DỰ ÁN: HỆ THỐNG SMART E-SHOP (SHOP AI) - TECHNOVA
### Tiêu chuẩn áp dụng: IEEE Std 830™-1998

---

## MỤC LỤC

1. [GIỚI THIỆU (INTRODUCTION)](#1-giới-thiệu-introduction)
   - 1.1 [Mục đích tài liệu (Purpose)](#11-mục-đích-tài-liệu-purpose)
   - 1.2 [Phạm vi hệ thống (Scope)](#12-phạm-vi-hệ-thống-scope)
   - 1.3 [Thuật ngữ và Từ viết tắt (Definitions, Acronyms, and Abbreviations)](#13-thuật-ngữ-và-từ-viết-tắt-definitions-acronyms-and-abbreviations)
2. [MÔ TẢ TỔNG QUAN (OVERALL DESCRIPTION)](#2-mô-tả-tổng-quan-overall-description)
   - 2.1 [Góc nhìn hệ thống (Product Perspective)](#21-góc-nhìn-hệ-thống-product-perspective)
   - 2.2 [Chức năng sản phẩm (Product Functions)](#22-chức-năng-sản-phẩm-product-functions)
   - 2.3 [Đặc điểm người dùng (User Classes and Characteristics)](#23-đặc-điểm-người-dùng-user-classes-and-characteristics)
   - 2.4 [Giả định và Phụ thuộc (Assumptions and Dependencies)](#24-giả-định-và-phụ-thuộc-assumptions-and-dependencies)
3. [CÁC YÊU CẦU CỤ THỂ (SPECIFIC REQUIREMENTS)](#3-các-yêu-cầu-cụ-thể-specific-requirements)
   - 3.1 [Yêu cầu giao diện bên ngoài (External Interface Requirements)](#31-yêu-cầu-giao-diện-bên-ngoài-external-interface-requirements)
   - 3.2 [Yêu cầu chức năng chi tiết (Detailed Functional Requirements)](#32-yêu-cầu-chức-năng-chi-tiết-detailed-functional-requirements)
   - 3.3 [Yêu cầu phi chức năng (Non-functional Requirements)](#33-yêu-cầu-phi-chức-năng-non-functional-requirements)
   - 3.4 [Danh sách User Stories chi tiết](#34-danh-sách-user-stories-chi-tiết)
4. [MÔ HÌNH HÓA THIẾT KẾ (DESIGN MODELING)](#4-mô-hình-hóa-thiết-kế-design-modeling)
   - 4.1 [Sơ đồ Use Case hệ thống](#41-sơ-đồ-use-case-hệ-thống)
   - 4.2 [Sơ đồ thực thể liên kết (ERD)](#42-sơ-đồ-thực-thể-liên-kết-erd)

---

## 1. GIỚI THIỆU (INTRODUCTION)

### 1.1 Mục đích tài liệu (Purpose)
Tài liệu Đặc tả Yêu cầu Phần mềm (SRS) này nhằm mục đích mô tả chi tiết, toàn diện và chính xác các yêu cầu chức năng (FR) và phi chức năng (NFR) cho hệ thống **Smart E-Shop (Shop AI)** của Công ty Bán lẻ thiết bị điện tử **TechNova**. 
Tài liệu này được biên soạn làm cơ sở để:
*   Đội ngũ phát triển (Developers) hiện thực hóa mã nguồn (Backend Spring Boot + Frontend Web).
*   Đội ngũ kiểm thử (Testers) xây dựng kịch bản kiểm thử (Test Cases).
*   Ban quản lý dự án và các bên liên quan kiểm tra, nghiệm thu phần mềm.

### 1.2 Phạm vi hệ thống (Scope)
Hệ thống **Smart E-Shop (Shop AI)** là giải pháp chuyển đổi số toàn diện hoạt động kinh doanh bán lẻ thiết bị điện tử của TechNova, thay thế hoàn toàn quy trình quản lý sổ sách và Excel thủ công.
*   **Mục tiêu giải quyết:**
    *   Cung cấp kênh bán hàng trực tuyến 24/7 giúp khách hàng tìm kiếm, xem thông tin và mua sắm điện thoại, laptop dễ dàng.
    *   Tối ưu hóa quản lý danh mục sản phẩm và kiểm kho cho nhân viên bộ phận kho.
    *   Cung cấp công cụ báo cáo doanh thu trực quan và phân quyền nội bộ linh hoạt cho cấp quản lý.
*   **Ngoài phạm vi (Out of Scope) trong pha này:** 
    *   Hệ thống chưa hỗ trợ giao vận tích hợp bên thứ ba (chỉ hỗ trợ giao hàng COD nội bộ).
    *   Chưa hỗ trợ thanh toán qua cổng thẻ điện tử (tập trung thanh toán tiền mặt COD).

### 1.3 Thuật ngữ và Từ viết tắt (Definitions, Acronyms, and Abbreviations)

| Thuật ngữ / Viết tắt | Ý nghĩa giải thích |
| :--- | :--- |
| **SRS** | *Software Requirements Specification* - Tài liệu đặc tả yêu cầu phần mềm. |
| **RBAC** | *Role-Based Access Control* - Cơ chế quản lý quyền truy cập dựa trên vai trò tĩnh. |
| **JWT** | *JSON Web Token* - Chuỗi mã hóa không trạng thái dùng để xác thực quyền truy cập API. |
| **AOP** | *Aspect-Oriented Programming* - Lập trình hướng khía cạnh, được dùng để ghi log lịch sử sửa đổi. |
| **COD** | *Cash on Delivery* - Phương thức thanh toán bằng tiền mặt khi nhận hàng. |
| **ERD** | *Entity Relationship Diagram* - Sơ đồ thực thể liên kết trong thiết kế cơ sở dữ liệu. |
| **Soft Delete** | *Xóa mềm* - Đánh dấu ẩn bản ghi thay vì xóa vật lý khỏi cơ sở dữ liệu để đảm bảo toàn vẹn. |
| **N+1 Query** | Lỗi hiệu năng phổ biến khi ORM thực hiện quá nhiều truy vấn SQL con không cần thiết. |

---

## 2. MÔ TẢ TỔNG QUAN (OVERALL DESCRIPTION)

### 2.1 Góc nhìn hệ thống (Product Perspective)
Hệ thống Smart E-Shop được xây dựng theo kiến trúc **3-Tier** tách biệt, giao tiếp qua giao thức RESTful API không trạng thái (Stateless):
*   **Presentation Layer (Client App):** Giao diện Web Responsive hỗ trợ cả trình duyệt máy tính và di động, xây dựng trên các công nghệ HTML/CSS/Javascript hiện đại.
*   **Application Layer (Backend Service):** Phát triển bằng framework **Spring Boot 4.x (Java 21)**, chịu trách nhiệm xử lý logic nghiệp vụ, quản lý bảo mật thông qua **Spring Security 6** và phân phối **JWT Token** xác thực.
*   **Database Layer:** Cơ sở dữ liệu quan hệ **MySQL 8.0**, quản lý dữ liệu thông qua **Spring Data JPA** kết hợp tối ưu hóa Connection Pool bằng **HikariCP**.

```
[Client Web UI] <--- HTTPS (REST/JSON + JWT) ---> [Spring Boot API Service] <--- JPA/HikariCP ---> [MySQL DB]
                                                           |
                                                [AOP Log Interceptor] ---> [AUDIT_LOGS Table]
```

### 2.2 Chức năng sản phẩm (Product Functions)
Hệ thống cung cấp các khối chức năng chính sau:
1.  **Phân hệ Xác thực & Bảo mật (Auth & RBAC):** Đăng ký, Đăng nhập và phân quyền truy cập thông qua 3 vai trò tĩnh: `CUSTOMER`, `STAFF`, `MANAGER`.
2.  **Phân hệ Khách hàng:** Xem danh mục, chi tiết thiết bị điện tử, quản lý giỏ hàng và đặt hàng chọn thanh toán COD.
3.  **Phân hệ Kho hàng (Admin):** Cung cấp các thao tác CRUD sản phẩm (sử dụng cơ chế Soft Delete) cho nhân viên có quyền `STAFF` hoặc `MANAGER`.
4.  **Phân hệ Quản lý (Admin):** Thống kê doanh thu tài chính và cấp quyền quản trị cho nhân viên (`STAFF` và `MANAGER`).
5.  **Phân hệ Ghi vết (Auditing):** Tự động ghi lại log thao tác dữ liệu sản phẩm của nhân viên bằng Spring AOP.

### 2.3 Đặc điểm người dùng (User Classes and Characteristics)

*   **Khách hàng (Customer):** 
    *   *Đặc điểm:* Người dùng công chúng, sử dụng trên nhiều thiết bị (PC, điện thoại). Yêu cầu giao diện thân thiện, phản hồi nhanh, thanh toán đơn giản và bảo mật thông tin cá nhân.
*   **Nhân viên kho (Warehouse Staff - STAFF):**
    *   *Đặc điểm:* Nhân viên nội bộ, thao tác trên máy tính tại kho. Yêu cầu giao diện nhập liệu sản phẩm khoa học, rõ ràng và cập nhật số lượng tồn kho chính xác.
*   **Quản lý (Manager - MANAGER):**
    *   *Đặc điểm:* Cấp quản trị, theo dõi hoạt động kinh doanh và điều hành nhân viên. Yêu cầu báo cáo doanh thu dưới dạng số liệu tổng hợp trực quan và khả năng điều chỉnh quyền hạn nhân viên nhanh chóng.

### 2.4 Giả định và Phụ thuộc (Assumptions and Dependencies)
*   **Giả định về Giỏ hàng (Stateless Cart):** Để đáp ứng hiệu năng chịu tải hàng chục ngàn truy cập đồng thời và giảm tải cho Database MySQL, giỏ hàng được thiết kế lưu trữ phi trạng thái (Stateless) tại Client-side (LocalStorage/SessionStorage). Dữ liệu giỏ hàng chỉ gửi lên Server để kiểm tra tồn kho và tính toán giá tại thời điểm Thanh toán (Checkout). Do đó, hệ thống không lưu trữ bảng `CARTS` trong Database.
*   **Giả định chung:** Người dùng truy cập hệ thống có thiết bị kết nối mạng Internet ổn định và trình duyệt hỗ trợ Javascript hiện đại.
*   **Phụ thuộc:**
    *   Hệ thống phụ thuộc vào tính sẵn sàng của máy chủ MySQL.
    *   Hệ thống phụ thuộc vào thời gian chạy chuẩn của máy chủ ứng dụng để lưu trữ đúng mốc thời gian (timestamps) của các hành vi và đơn hàng.

---

## 3. CÁC YÊU CẦU CỤ THỂ (SPECIFIC REQUIREMENTS)

### 3.1 Yêu cầu giao diện bên ngoài (External Interface Requirements)

#### 3.1.1 Giao diện người dùng (User Interfaces)
*   **Giao diện Client (Dành cho Khách hàng):** Thiết kế responsive thích ứng tốt với PC, Tablet, Smartphone. Trang chủ hiển thị nổi bật danh sách sản phẩm nổi bật (điện thoại, laptop) kèm giá bán và bộ lọc tìm kiếm.
*   **Giao diện Admin (Dành cho Nhân viên/Quản lý):** Bảng điều khiển quản trị (Dashboard) chỉ hiển thị khi đăng nhập bằng tài khoản có vai trò `STAFF` hoặc `MANAGER`. Giao diện này cung cấp form điền thông tin sản phẩm và biểu đồ trực quan biểu thị doanh thu cho Manager.

#### 3.1.2 Giao diện phần mềm (Software Interfaces)
*   **Hệ điều hành máy chủ:** Tương thích với Linux (Ubuntu Server/CentOS) hoặc Windows Server.
*   **Runtime Environment:** Java Runtime Environment (JRE) phiên bản 17 trở lên.
*   **Database Engine:** MySQL Database Server phiên bản 8.0 trở lên.
*   **API Protocol:** RESTful API sử dụng định dạng dữ liệu truyền nhận **JSON**.

### 3.2 Yêu cầu chức năng chi tiết (Detailed Functional Requirements)

#### 3.2.1 Đăng ký tài khoản (Register)
*   **Tác nhân kích hoạt:** Khách vãng lai.
*   **Luồng xử lý chính:**
    1.  Người dùng nhập Họ tên, Email, Mật khẩu.
    2.  Hệ thống kiểm tra định dạng email và tính duy nhất của email trong cơ sở dữ liệu.
    3.  Mật khẩu được mã hóa thông qua **BCrypt**.
    4.  Hệ thống tạo bản ghi mới trong bảng `USERS`, mặc định gán vai trò `ROLE_CUSTOMER` trong bảng liên kết `USER_ROLES` và trả về thông báo đăng ký thành công.

#### 3.2.2 Đăng nhập & Xác thực (Login)
*   **Tác nhân kích hoạt:** Khách hàng, Nhân viên kho, Quản lý.
*   **Luồng xử lý chính:**
    1.  Người dùng gửi Email và Mật khẩu.
    2.  Hệ thống truy vấn thông tin User từ email và so khớp mật khẩu đã băm bằng thư viện Spring Security.
    3.  Nếu khớp, hệ thống tạo ra một chuỗi JWT Token có chứa thông tin định danh và danh sách quyền hạn (Roles) của user, thiết lập thời gian hết hạn là 1 giờ.
    4.  Trả về mã JWT dưới dạng JSON cho Client lưu trữ.

#### 3.2.3 Đặt hàng và Thanh toán tiền mặt (Checkout COD)
*   **Tác nhân kích hoạt:** Khách hàng (`CUSTOMER` - đã đăng nhập).
*   **Luồng xử lý chính:**
    1.  Khách hàng kích hoạt nút "Thanh toán" từ giỏ hàng, nhập địa chỉ nhận hàng.
    2.  Hệ thống mở một transaction kiểm tra số lượng tồn kho (`stock`) của từng sản phẩm trong giỏ hàng.
    3.  *Nếu đủ hàng:*
        *   Trừ số lượng tương ứng trong trường `stock` của bảng `PRODUCTS`.
        *   Tạo bản ghi mới trong bảng `ORDERS` với trạng thái `status = 'PENDING'` và `payment_method = 'COD'`.
        *   Tạo các bản ghi tương ứng trong bảng `ORDER_ITEMS` lưu thông tin giá bán tại thời điểm mua.
        *   Làm sạch giỏ hàng hiện tại.
    4.  *Nếu không đủ hàng:* Hoàn trả (rollback) transaction và trả về lỗi thông báo sản phẩm đã hết hàng/không đủ số lượng tồn kho.

#### 3.2.4 Hủy đơn hàng và Hoàn tồn kho (Cancel Order & Restock)
*   **Tác nhân kích hoạt:** Khách hàng (`CUSTOMER`), Quản lý (`MANAGER`).
*   **Luồng xử lý chính:**
    1.  Khách hàng chọn yêu cầu hủy đơn hàng (chỉ khả dụng khi trạng thái đơn là `PENDING`). Quản lý có quyền hủy đơn ở trạng thái `PENDING` hoặc `CONFIRMED`.
    2.  Hệ thống mở một transaction, cập nhật trạng thái đơn hàng thành `CANCELLED`.
    3.  Hệ thống truy vấn danh sách `ORDER_ITEMS` của đơn hàng này và thực hiện cộng hoàn lại số lượng sản phẩm tương ứng vào trường `stock` của các sản phẩm đó trong bảng `PRODUCTS`.
    4.  Lưu vết hành động thay đổi trạng thái đơn hàng và trả về kết quả thành công.

#### 3.2.5 Quản lý Sản phẩm (CRUD & Soft Delete)
*   **Tác nhân kích hoạt:** Nhân viên kho (`STAFF`), Quản lý (`MANAGER`).
*   **Luồng xử lý chính:**
    1.  Nhân viên gửi yêu cầu CRUD thông tin sản phẩm.
    2.  **Trường hợp Thêm/Sửa:** Validate dữ liệu đầu vào (tên sản phẩm không được trống, giá bán > 0, tồn kho >= 0). Hệ thống cập nhật bảng `PRODUCTS`.
    3.  **Trường hợp Xóa (Soft Delete):** Hệ thống không chạy câu lệnh `DELETE FROM PRODUCTS` mà thực hiện `UPDATE PRODUCTS SET active = false WHERE id = ?`. Bản ghi sản phẩm vẫn tồn tại trong DB để duy trì mối quan hệ khóa ngoại với bảng `ORDER_ITEMS` nhưng sẽ bị ẩn trên giao diện bán hàng Client.

#### 3.2.5 Ghi log lịch sử chỉnh sửa bằng AOP (Auditing)
*   **Tác nhân kích hoạt:** Hệ thống (tự động kích hoạt khi Staff/Manager thay đổi sản phẩm).
*   **Luồng xử lý chính:**
    1.  AOP Aspect đánh chặn các phương thức thay đổi dữ liệu trong `ProductService` (được đánh dấu bởi các hành động thêm, sửa, xóa).
    2.  Trích xuất thông tin ID người thực hiện từ Security Context (JWT), thời gian thực hiện, loại hành động (CREATE/UPDATE/DELETE) và giá trị thay đổi.
    3.  Tạo bản ghi mới ghi nhận sự kiện vào bảng `AUDIT_LOGS` một cách bất đồng bộ để tránh ảnh hưởng đến thời gian phản hồi API của nhân viên kho.

#### 3.2.6 Thống kê Doanh thu (Analytics)
*   **Tác nhân kích hoạt:** Quản lý (`MANAGER`).
*   **Luồng xử lý chính:**
    1.  Manager yêu cầu xem thống kê doanh thu theo khoảng thời gian (ngày bắt đầu, ngày kết thúc).
    2.  Hệ thống tính tổng doanh thu (`total_amount`) từ các đơn hàng có trạng thái thành công trong khoảng thời gian yêu cầu.
    3.  Trả về dữ liệu tổng hợp và danh sách doanh thu theo mốc thời gian để vẽ biểu đồ tại client.

---

### 3.3 Yêu cầu phi chức năng (Non-functional Requirements)

#### 3.3.1 Bảo mật (Security)
*   **Mã hóa dữ liệu:** Sử dụng thuật toán **BCrypt** với độ phức tạp (strength/log rounds) được thiết lập tối ưu để băm mật khẩu trước khi lưu trữ vào DB.
*   **Bảo vệ Endpoint API:** 
    *   Áp dụng **Spring Security 6** cấu hình bộ lọc xác thực (JWT Filter). Các endpoint có tiền tố `/api/v1/admin/**` bắt buộc phải yêu cầu xác thực và có quyền hạn thích hợp.
    *   Toàn bộ cấu hình CORS được thiết lập nghiêm ngặt, chỉ cho phép các domain tin cậy từ phía Client truy cập API.
    *   Khi xảy ra lỗi xác thực (chưa đăng nhập hoặc không đủ quyền), hệ thống phải bắt exception và định dạng lại response lỗi thành định dạng JSON chuẩn với HTTP status code tương ứng (401/403) thay vì trả về giao diện lỗi mặc định của máy chủ Spring Boot.
*   **NFR-SEC-05 (Cơ chế gia hạn token và xử lý hết hạn JWT):**
    *   Hệ thống không lưu trữ trạng thái token trên server (Stateless). Khi token JWT hết hạn (1 giờ), Client tự động xóa token cũ và điều hướng người dùng đến trang đăng nhập hoặc sử dụng Refresh Token để gia hạn tự động mà không làm gián đoạn trải nghiệm người dùng (nếu có mở rộng).

#### 3.3.2 Hiệu năng & Tải (Performance & Scalability)
*   **Thời gian phản hồi (Response Time):** 95% các API xem thông tin sản phẩm và giỏ hàng phải phản hồi dưới **500ms** trong điều kiện có hàng ngàn truy cập đồng thời.
*   **Tối ưu hóa Database (N+1 Query Prevention):**
    *   Mối quan hệ Nhiều - Nhiều giữa `USERS` và `ROLES` cũng như Một - Nhiều giữa `ORDERS` và `ORDER_ITEMS` phải cấu hình mặc định là `FetchType.LAZY`.
    *   Sử dụng `@EntityGraph` hoặc các câu lệnh truy vấn có chỉ định `JOIN FETCH` khi cần lấy đồng thời cả thực thể cha và danh sách thực thể con để gom các câu truy vấn nhỏ lẻ lại thành 1 câu truy vấn SQL duy nhất.
*   **Database Connection Pool:** Cấu hình **HikariCP** làm connection pool mặc định, thiết lập kích thước pool (maximumPoolSize) phù hợp và thời gian timeout hợp lý để tránh treo kết nối database.

#### 3.3.3 Tính sẵn sàng & Độ tin cậy (Availability & Fault Tolerance)
*   **Chống bán vượt mức tồn kho (Over-selling Prevention):**
    *   Khi khách hàng thanh toán COD, hệ thống phải sử dụng cơ chế khóa (Locking) thích hợp trên cơ sở dữ liệu để tránh tình trạng nhiều luồng xử lý đồng thời làm giảm tồn kho xuống dưới mức 0 (Over-selling).
    *   Sử dụng cơ chế khóa bi quan (`Pessimistic Write Lock`) hoặc khóa lạc quan (`Optimistic Lock` bằng phiên bản `@Version`) trong Spring Data JPA tại luồng thanh toán để đảm bảo tính nhất quán của số lượng hàng trong kho.
*   **Quản lý Transaction:** Toàn bộ nghiệp vụ đặt hàng (trừ kho, tạo hóa đơn, tạo chi tiết hóa đơn) phải được đặt trong một Transaction quản lý bởi chú thích `@Transactional`. Nếu bất kỳ bước nào thất bại, toàn bộ tiến trình phải được rollback hoàn toàn về trạng thái trước đó.
*   **Uptime:** Hệ thống phải đảm bảo hoạt động ổn định liên tục với tỷ lệ uptime tối thiểu đạt **99.9%**, có cơ chế bắt lỗi tập trung (Global Exception Handling) để trả về thông báo an toàn, không làm sập luồng ứng dụng chính khi phát sinh lỗi dữ liệu.
*   **NFR-REL-04 (Giải quyết tranh chấp tồn kho - Concurrency Control):**
    *   Để xử lý luồng hàng chục ngàn truy cập đồng thời thực hiện mua hàng, hệ thống sử dụng khóa bi quan (`@Lock(LockModeType.PESSIMISTIC_WRITE)`) tại hàm truy vấn sản phẩm trong Repository khi thực hiện luồng thanh toán đơn hàng. Các request đồng thời vào cùng một sản phẩm sẽ phải xếp hàng đợi giải phóng lock, ngăn chặn việc đọc sai số lượng tồn kho và triệt tiêu hoàn toàn lỗi bán vượt mức tồn kho (Over-selling).

### 3.4 Danh sách User Stories chi tiết

#### US01: Xác thực & Đăng nhập tài khoản (Authentication)
*   **User Story:**
    *   **Là một:** Khách hàng (Customer) hoặc Nhân viên (Staff/Manager).
    *   **Tôi muốn:** Đăng ký và đăng nhập tài khoản cá nhân thông qua cơ chế mã hóa mật khẩu và JWT Token.
    *   **Để:** Đảm bảo an toàn bảo mật cho dữ liệu cá nhân cũng như các hành động nghiệp vụ tiếp theo trên hệ thống.
*   **Tiêu chí nghiệm thu (Acceptance Criteria):**
    *   **AC 1: Đăng ký tài khoản Khách hàng mới**
        *   **Given:** Khách vãng lai đang ở giao diện đăng ký tài khoản.
        *   **When:** Điền đầy đủ thông tin: Họ tên, Email hợp lệ (chưa tồn tại trên hệ thống), Mật khẩu (từ 8 ký tự trở lên), và nhấn nút "Đăng ký".
        *   **Then:** Hệ thống lưu thông tin người dùng mới với mật khẩu đã băm bằng **BCrypt**, mặc định gán vai trò `ROLE_CUSTOMER`, thiết lập tài khoản hoạt động (`active = true`) và trả về thông báo đăng ký thành công dạng JSON.
    *   **AC 2: Đăng nhập hệ thống thành công**
        *   **Given:** Người dùng đã có tài khoản hoạt động trên hệ thống.
        *   **When:** Người dùng nhập chính xác Email và Mật khẩu tại giao diện đăng nhập và nhấn "Đăng nhập".
        *   **Then:** Hệ thống kiểm tra xác thực thành công, sinh mã **JWT Token** (hạn dùng 1 giờ) chứa ID, Email và danh sách vai trò (Roles) của user, trả về Token này cùng mã HTTP `200 OK`.
    *   **AC 3: Đăng nhập thất bại do thông tin không chính xác**
        *   **Given:** Người dùng đang ở giao diện đăng nhập.
        *   **When:** Người dùng nhập sai Email hoặc Mật khẩu và nhấn "Đăng nhập".
        *   **Then:** Hệ thống chặn đăng nhập, trả về mã HTTP `401 Unauthorized` kèm thông báo lỗi chi tiết dạng JSON ("Tài khoản hoặc mật khẩu không chính xác").

#### US02: Giỏ hàng & Thanh toán COD (Cart & Checkout)
*   **User Story:**
    *   **Là một:** Khách hàng (`CUSTOMER` - đã đăng nhập).
    *   **Tôi muốn:** Thêm sản phẩm vào giỏ hàng và thanh toán bằng hình thức tiền mặt khi nhận hàng (COD).
    *   **Để:** Chọn mua các mặt hàng thiết bị điện tử yêu thích và nhận hàng thanh toán tại nhà.
*   **Tiêu chí nghiệm thu (Acceptance Criteria):**
    *   **AC 1: Thêm thiết bị vào giỏ hàng thành công**
        *   **Given:** Khách hàng đã đăng nhập và đang xem chi tiết sản phẩm "Laptop Asus Rog" (số lượng tồn kho: 5).
        *   **When:** Khách hàng chọn số lượng mua là 2 và bấm "Thêm vào giỏ hàng".
        *   **Then:** Hệ thống ghi nhận sản phẩm vào giỏ hàng của người dùng, số lượng tồn kho của sản phẩm vẫn giữ nguyên là 5 trong DB.
    *   **AC 2: Đặt hàng thành công bằng hình thức COD**
        *   **Given:** Khách hàng đã đăng nhập, giỏ hàng có 2 chiếc "Laptop Asus Rog", tồn kho thực tế là 5 chiếc.
        *   **When:** Khách hàng điền thông tin địa chỉ giao hàng, chọn thanh toán COD và bấm "Xác nhận đặt hàng".
        *   **Then:** Hệ thống mở Transaction: tạo đơn hàng `ORDERS` mới ở trạng thái `PENDING`, tạo chi tiết `ORDER_ITEMS` với giá bán hiện tại, trừ số lượng tồn kho sản phẩm xuống còn 3, làm sạch giỏ hàng và trả về thông báo thành công.
    *   **AC 3: Đặt hàng thất bại do hết hàng (Over-selling prevention)**
        *   **Given:** Khách hàng có 2 chiếc "Laptop Asus Rog" trong giỏ hàng, nhưng tồn kho thực tế trong DB lúc này chỉ còn 1 chiếc do khách hàng khác vừa mua trước đó.
        *   **When:** Khách hàng bấm "Xác nhận đặt hàng".
        *   **Then:** Hệ thống sử dụng khóa dữ liệu (`Pessimistic/Optimistic Lock`), phát hiện không đủ tồn kho, lập tiếp rollback toàn bộ Transaction, giữ nguyên tồn kho là 1, và trả về thông báo lỗi "Sản phẩm đã hết hàng hoặc không đủ số lượng tồn kho".

#### US03: Quản lý Kho sản phẩm (Inventory Management)
*   **User Story:**
    *   **Là một:** Nhân viên kho (`STAFF` hoặc `MANAGER`).
    *   **Tôi muốn:** Thực hiện Thêm, Sửa và Xóa mềm sản phẩm trong kho.
    *   **Để:** Cập nhật thông tin và số lượng tồn kho chính xác của các thiết bị điện tử lên hệ thống bán hàng.
*   **Tiêu chí nghiệm thu (Acceptance Criteria):**
    *   **AC 1: Thêm sản phẩm mới hợp lệ**
        *   **Given:** Nhân viên đã đăng nhập thành công với vai trò `STAFF` hoặc `MANAGER`.
        *   **When:** Nhân viên điền thông tin sản phẩm mới (Tên: "iPhone 15 Pro Max", Giá: 30,000,000, Tồn kho: 20) và bấm "Lưu".
        *   **Then:** Hệ thống lưu sản phẩm mới vào DB với trường `active = true`, AOP Audit Log tự động ghi nhận vết thao tác (Người tạo, thời gian, dữ liệu tạo), trả về thông báo thành công.
    *   **AC 2: Sửa đổi giá sản phẩm thất bại do giá không hợp lệ**
        *   **Given:** Nhân viên đang chỉnh sửa sản phẩm "iPhone 15 Pro Max".
        *   **When:** Nhân viên thay đổi giá thành -5,000,000 VND và bấm "Cập nhật".
        *   **Then:** Hệ thống từ chối cập nhật, trả về mã HTTP `400 Bad Request` kèm thông điệp Validation lỗi "Giá sản phẩm phải lớn hơn 0".
    *   **AC 3: Xóa mềm sản phẩm để bảo vệ đơn hàng lịch sử**
        *   **Given:** Sản phẩm "Laptop Dell XPS" có ID là 5, đã từng được khách hàng đặt mua trong quá khứ.
        *   **When:** Nhân viên kho nhấn nút "Xóa" sản phẩm này.
        *   **Then:** Hệ thống không xóa vật lý bản ghi trong DB mà chạy câu lệnh update trường `active = false`, AOP Audit Log lưu vết hành động xóa mềm. Khách hàng không tìm thấy sản phẩm này trên UI bán hàng, nhưng hóa đơn lịch sử chứa sản phẩm ID 5 vẫn hiển thị đầy đủ thông tin.

#### US04: Xem Báo cáo Doanh thu (Reporting)
*   **User Story:**
    *   **Là một:** Quản lý (Manager).
    *   **Tôi muốn:** Xem báo cáo thống kê doanh thu tài chính theo khoảng thời gian tùy chọn.
    *   **Để:** Đánh giá kết quả kinh doanh và đề ra định hướng phát triển sản phẩm phù hợp.
*   **Tiêu chí nghiệm thu (Acceptance Criteria):**
    *   **AC 1: Manager xem báo cáo doanh thu thành công**
        *   **Given:** Người dùng đã đăng nhập với vai trò `MANAGER`.
        *   **When:** Người dùng chọn khoảng thời gian từ "01/07/2026" đến "15/07/2026" và nhấn nút "Xem thống kê".
        *   **Then:** Hệ thống tính toán tổng giá trị các đơn hàng có trạng thái thành công trong khoảng thời gian này và trả về kết quả số liệu chi tiết kèm đồ thị dữ liệu tăng trưởng.
    *   **AC 2: Nhân viên kho bị từ chối xem báo cáo doanh thu**
        *   **Given:** Người dùng đã đăng nhập với vai trò `STAFF` (không có quyền `MANAGER`).
        *   **When:** Người dùng cố gắng gửi request truy cập API `/api/v1/admin/revenue`.
        *   **Then:** Hệ thống chặn truy cập, trả về mã HTTP `403 Forbidden` kèm cấu trúc thông tin lỗi chuẩn JSON.

#### US05: Quản lý Phân quyền (Role Management)
*   **User Story:**
    *   **Là một:** Quản lý (Manager).
    *   **Tôi muốn:** Thay đổi quyền hạn (Role) của các tài khoản nhân viên khác sang STAFF hoặc MANAGER.
    *   **Để:** Phân công nhiệm vụ hệ thống chính xác và kịp thời cho nhân sự.
*   **Tiêu chí nghiệm thu (Acceptance Criteria):**
    *   **AC 1: Thay đổi vai trò nhân viên thành công**
        *   **Given:** Manager đã đăng nhập và đang xem danh sách nhân sự.
        *   **When:** Manager chọn tài khoản của nhân viên `nv01@technova.com`, thay đổi quyền của họ từ `STAFF` thành `MANAGER` và nhấn "Lưu".
        *   **Then:** Hệ thống cập nhật bảng liên kết `USER_ROLES` của tài khoản này. Ở lần gửi request kế tiếp, Client của nhân viên này sẽ được xác thực với quyền `MANAGER`.

---

## 4. MÔ HÌNH HÓA THIẾT KẾ (DESIGN MODELING)

### 4.1 Sơ đồ Use Case hệ thống
```mermaid
graph TB
    %% Thiết lập kiểu hiển thị cho Actor và Use Case
    classDef actor fill:#e1f5fe,stroke:#01579b,stroke-width:2px,color:#01579b;
    classDef usecase fill:#efebe9,stroke:#4e342e,stroke-width:1.5px,rx:15px,ry:15px;
    classDef system stroke:#37474f,stroke-dasharray: 5 5,stroke-width:2px;

    %% Actors
    Guest((Khách vãng lai)):::actor
    Customer((Khách hàng)):::actor
    Staff((Nhân viên kho)):::actor
    Manager((Quản lý)):::actor

    subgraph System ["Ranh giới hệ thống (Smart E-Shop - TechNova)"]
        %% Public Use Cases
        UC_View["Xem sản phẩm<br>(Điện thoại, Laptop)"]:::usecase
        UC_Register["Đăng ký tài khoản"]:::usecase
        UC_Login["Đăng nhập (Nhận JWT)"]:::usecase

        %% Customer Use Cases
        UC_Cart["Quản lý giỏ hàng"]:::usecase
        UC_Checkout["Thanh toán đơn hàng (COD)"]:::usecase

        %% Internal Use Cases
        UC_Inventory["Quản lý kho sản phẩm<br>(CRUD - Soft Delete)"]:::usecase
        UC_Audit["Ghi vết AOP Audit Log"]:::usecase
        UC_Revenue["Xem thống kê doanh thu"]:::usecase
        UC_Roles["Quản lý phân quyền<br>(Staff & Manager Roles)"]:::usecase
    end

    %% Mối quan hệ của Khách vãng lai
    Guest --> UC_View
    Guest --> UC_Register
    Guest --> UC_Login

    %% Mối quan hệ của Khách hàng (Được kế thừa hành vi xem từ Guest)
    Customer --> UC_View
    Customer --> UC_Cart
    Customer --> UC_Checkout

    %% Mối quan hệ của Nhân viên kho
    Staff --> UC_Login
    Staff --> UC_Inventory

    %% Mối quan hệ của Quản lý
    Manager --> UC_Login
    Manager --> UC_Inventory
    Manager --> UC_Revenue
    Manager --> UC_Roles

    %% Mối quan hệ Include / Extend giữa các Use Case
    UC_Cart -.->|"<<include>>"| UC_Login
    UC_Checkout -.->|"<<include>>"| UC_Login
    UC_Inventory -.->|"<<include>>"| UC_Login
    UC_Revenue -.->|"<<include>>"| UC_Login
    UC_Roles -.->|"<<include>>"| UC_Login

    UC_Inventory -.->|"<<include>>"| UC_Audit

    %% Định nghĩa khu vực hiển thị
    style System fill:#fafafa,stroke:#37474f,stroke-width:2px
```

### 4.2 Sơ đồ thực thể liên kết (ERD)
```mermaid
erDiagram
    USERS {
        bigint id PK "Khóa chính tự tăng"
        varchar username "Tên đăng nhập duy nhất"
        varchar password "Mật khẩu mã hóa BCrypt"
        varchar email "Email duy nhất"
        varchar full_name "Họ và tên người dùng"
        boolean active "Trạng thái hoạt động tài khoản"
        datetime created_at "Thời gian tạo tài khoản"
        datetime updated_at "Thời gian cập nhật gần nhất"
    }

    ROLES {
        bigint id PK "Khóa chính tự tăng"
        varchar name "Tên vai trò (ROLE_CUSTOMER, ROLE_STAFF, ROLE_MANAGER)"
        varchar description "Mô tả vai trò"
    }

    USER_ROLES {
        bigint user_id FK "Khóa ngoại tham chiếu USERS"
        bigint role_id FK "Khóa ngoại tham chiếu ROLES"
    }

    PRODUCTS {
        bigint id PK "Khóa chính tự tăng"
        varchar name "Tên thiết bị (Điện thoại, Laptop)"
        varchar category "Phân loại (MOBILE, LAPTOP)"
        double price "Giá bán sản phẩm (lớn hơn 0)"
        int stock "Số lượng tồn kho"
        boolean active "Trạng thái kinh doanh (Soft Delete: false = Đã xóa mềm)"
        datetime created_at "Thời gian thêm sản phẩm"
        datetime updated_at "Thời gian cập nhật sản phẩm"
    }

    ORDERS {
        bigint id PK "Khóa chính tự tăng"
        bigint user_id FK "Khóa ngoại tham chiếu USERS"
        datetime order_date "Thời gian đặt hàng"
        double total_amount "Tổng giá trị đơn hàng"
        varchar status "Trạng thái đơn hàng (PENDING, CONFIRMED, DELIVERED, CANCELLED)"
        varchar shipping_address "Địa chỉ nhận hàng"
        varchar payment_method "Phương thức thanh toán (COD)"
    }

    ORDER_ITEMS {
        bigint id PK "Khóa chính tự tăng"
        bigint order_id FK "Khóa ngoại tham chiếu ORDERS"
        bigint product_id FK "Khóa ngoại tham chiếu PRODUCTS"
        int quantity "Số lượng sản phẩm mua"
        double price "Đơn giá tại thời điểm mua"
    }

    AUDIT_LOGS {
        bigint id PK "Khóa chính tự tăng"
        bigint user_id "ID nhân viên thực hiện (FK logic)"
        varchar action_type "Loại hành động (CREATE, UPDATE, DELETE)"
        varchar entity_name "Tên bảng tác động (PRODUCTS)"
        bigint entity_id "ID của bản ghi bị tác động"
        text old_value "Giá trị cũ (JSON format)"
        text new_value "Giá trị mới (JSON format)"
        datetime action_time "Thời gian thực hiện log"
    }

    %% Thiết lập mối quan hệ
    USERS ||--|{ USER_ROLES : "gán"
    ROLES ||--|{ USER_ROLES : "thuộc"
    USERS ||--o{ ORDERS : "đặt hàng"
    ORDERS ||--|{ ORDER_ITEMS : "chi tiết"
    PRODUCTS ||--o{ ORDER_ITEMS : "được mua"
```
