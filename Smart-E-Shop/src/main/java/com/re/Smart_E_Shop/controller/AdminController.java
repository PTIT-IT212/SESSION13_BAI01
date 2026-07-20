package com.re.Smart_E_Shop.controller;

import com.re.Smart_E_Shop.entity.Order;
import com.re.Smart_E_Shop.repository.OrderRepository;
import com.re.Smart_E_Shop.service.AuthService;
import com.re.Smart_E_Shop.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Controller cung cấp các API quản lý tối cao dành riêng cho Quản lý (Manager Only).
 */
@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

    private final AuthService authService;
    private final OrderRepository orderRepository;
    private final OrderService orderService;

    public AdminController(AuthService authService,
                           OrderRepository orderRepository,
                           OrderService orderService) {
        this.authService = authService;
        this.orderRepository = orderRepository;
        this.orderService = orderService;
    }

    /**
     * API gán vai trò STAFF hoặc MANAGER cho một tài khoản nhân sự (Manager Only).
     */
    @PutMapping("/users/{id}/role")
    public ResponseEntity<String> assignRole(@PathVariable Long id, @RequestParam String roleName) {
        authService.assignRole(id, roleName);
        return ResponseEntity.ok("Cập nhật vai trò nhân sự thành công!");
    }

    /**
     * API xem báo cáo thống kê doanh thu theo thời gian phục vụ biểu đồ (Manager Only).
     */
    @GetMapping("/revenue")
    public ResponseEntity<Map<String, Object>> getRevenueReport(
            @RequestParam String startDate, // Định dạng yyyy-MM-dd
            @RequestParam String endDate) {

        LocalDateTime start = LocalDate.parse(startDate).atStartOfDay();
        LocalDateTime end = LocalDate.parse(endDate).atTime(LocalTime.MAX);

        // Doanh thu chỉ được tính từ các đơn hàng có trạng thái DELIVERED (Đã giao hàng thành công)
        List<Order> orders = orderRepository.findByStatusAndOrderDateBetween("DELIVERED", start, end);

        double totalRevenue = orders.stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();

        long totalOrders = orders.size();

        // Nhóm doanh thu theo từng ngày để vẽ biểu đồ tại client
        Map<String, Double> chartData = orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getOrderDate().toLocalDate().toString(),
                        Collectors.summingDouble(Order::getTotalAmount)
                ));

        Map<String, Object> response = new HashMap<>();
        response.put("totalRevenue", totalRevenue);
        response.put("totalOrders", totalOrders);
        response.put("chartData", chartData);
        response.put("startDate", startDate);
        response.put("endDate", endDate);

        return ResponseEntity.ok(response);
    }

    /**
     * API hủy đơn hàng bởi Quản lý (Manager Only).
     * Cho phép hủy các đơn hàng chưa giao (PENDING hoặc CONFIRMED) và tự động hoàn trả tồn kho.
     */
    @PostMapping("/orders/{id}/cancel")
    public ResponseEntity<String> cancelOrderByManager(@PathVariable Long id) {
        orderService.cancelOrderByManager(id);
        return ResponseEntity.ok("Quản lý đã hủy đơn hàng và hoàn kho thành công!");
    }
}
