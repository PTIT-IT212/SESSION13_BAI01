package com.re.Smart_E_Shop.controller;

import com.re.Smart_E_Shop.dto.CheckoutRequest;
import com.re.Smart_E_Shop.entity.Order;
import com.re.Smart_E_Shop.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

/**
 * Controller xử lý các API giao dịch đơn hàng của Khách hàng.
 */
@RestController
@RequestMapping("/api/v1/customer")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    /**
     * API Thanh toán giỏ hàng bằng hình thức COD (Yêu cầu quyền CUSTOMER).
     */
    @PostMapping("/checkout")
    public ResponseEntity<Order> checkout(@Valid @RequestBody CheckoutRequest request, Principal principal) {
        Order order = orderService.checkout(request, principal.getName());
        return ResponseEntity.ok(order);
    }

    /**
     * API Xem lịch sử đặt hàng của Khách hàng (Yêu cầu quyền CUSTOMER).
     */
    @GetMapping("/orders")
    public ResponseEntity<List<Order>> getOrderHistory(Principal principal) {
        List<Order> orders = orderService.getOrderHistory(principal.getName());
        return ResponseEntity.ok(orders);
    }

    /**
     * API Khách hàng tự hủy đơn hàng PENDING (Yêu cầu quyền CUSTOMER).
     */
    @PostMapping("/orders/{id}/cancel")
    public ResponseEntity<String> cancelOrder(@PathVariable Long id, Principal principal) {
        orderService.cancelOrder(id, principal.getName());
        return ResponseEntity.ok("Hủy đơn hàng thành công!");
    }
}
