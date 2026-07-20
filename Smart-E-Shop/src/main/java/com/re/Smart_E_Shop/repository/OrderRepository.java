package com.re.Smart_E_Shop.repository;

import com.re.Smart_E_Shop.entity.Order;
import com.re.Smart_E_Shop.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository xử lý các thao tác dữ liệu với thực thể Order.
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    /**
     * Lấy danh sách đơn hàng của một người dùng cụ thể.
     * Sử dụng @EntityGraph để lấy luôn danh sách orderItems và sản phẩm đi kèm nhằm tránh lỗi N+1 Query.
     */
    @EntityGraph(attributePaths = {"orderItems", "orderItems.product"})
    List<Order> findByUserOrderByOrderDateDesc(User user);

    /**
     * Truy xuất các đơn hàng có trạng thái thành công trong khoảng thời gian (dùng cho thống kê doanh thu).
     */
    @EntityGraph(attributePaths = {"orderItems", "orderItems.product"})
    List<Order> findByStatusAndOrderDateBetween(String status, LocalDateTime start, LocalDateTime end);
}
