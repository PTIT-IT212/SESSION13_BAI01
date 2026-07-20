package com.re.Smart_E_Shop.service;

import com.re.Smart_E_Shop.dto.CheckoutRequest;
import com.re.Smart_E_Shop.dto.OrderItemRequest;
import com.re.Smart_E_Shop.entity.Order;
import com.re.Smart_E_Shop.entity.OrderItem;
import com.re.Smart_E_Shop.entity.Product;
import com.re.Smart_E_Shop.entity.User;
import com.re.Smart_E_Shop.exception.CustomException;
import com.re.Smart_E_Shop.repository.OrderRepository;
import com.re.Smart_E_Shop.repository.ProductRepository;
import com.re.Smart_E_Shop.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Service quản lý các nghiệp vụ liên quan đến Đơn hàng (Thanh toán COD, Hủy đơn, Hoàn kho).
 */
@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository,
                        ProductRepository productRepository,
                        UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    /**
     * Nghiệp vụ Thanh toán COD an toàn.
     * Sử dụng Khóa bi quan (Pessimistic Locking) để giải quyết tranh chấp tồn kho dưới tải trọng cao.
     */
    @Transactional
    public Order checkout(CheckoutRequest request, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new CustomException("Không tìm thấy thông tin tài khoản người dùng."));

        Order order = Order.builder()
                .user(user)
                .shippingAddress(request.getShippingAddress())
                .paymentMethod("COD")
                .status("PENDING")
                .orderDate(LocalDateTime.now())
                .build();

        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0;

        for (OrderItemRequest itemReq : request.getItems()) {
            // 1. Lấy sản phẩm và áp dụng khóa bi quan (SELECT ... FOR UPDATE)
            Product product = productRepository.findProductByIdForUpdate(itemReq.getProductId())
                    .orElseThrow(() -> new CustomException("Sản phẩm không khả dụng hoặc đã ngừng kinh doanh. ID: " + itemReq.getProductId()));

            // 2. Kiểm tra tồn kho
            if (product.getStock() < itemReq.getQuantity()) {
                throw new CustomException("Sản phẩm '" + product.getName() + "' không đủ số lượng tồn kho (Còn lại: " + product.getStock() + ").");
            }

            // 3. Trừ tồn kho
            product.setStock(product.getStock() - itemReq.getQuantity());
            productRepository.save(product);

            // 4. Tạo chi tiết đơn hàng
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemReq.getQuantity())
                    .price(product.getPrice()) // Lưu lại đơn giá tại thời điểm mua
                    .build();

            orderItems.add(orderItem);
            totalAmount += product.getPrice() * itemReq.getQuantity();
        }

        order.setOrderItems(orderItems);
        order.setTotalAmount(totalAmount);

        return orderRepository.save(order);
    }

    /**
     * Nghiệp vụ Hủy đơn hàng và Hoàn trả lại số lượng tồn kho.
     */
    @Transactional
    public void cancelOrder(Long orderId, String userEmail) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new CustomException("Không tìm thấy đơn hàng có ID: " + orderId));

        // Bảo mật: Khách hàng chỉ được hủy đơn hàng của chính họ
        if (!order.getUser().getEmail().equals(userEmail)) {
            throw new CustomException("Bạn không có quyền thực hiện hành động này.");
        }

        // Chỉ được hủy đơn hàng đang ở trạng thái Chờ xác nhận (PENDING)
        if (!"PENDING".equalsIgnoreCase(order.getStatus())) {
            throw new CustomException("Đơn hàng này không thể hủy vì đã được xử lý (Trạng thái hiện tại: " + order.getStatus() + ").");
        }

        // 1. Đổi trạng thái sang CANCELLED
        order.setStatus("CANCELLED");

        // 2. Hoàn tồn kho sản phẩm
        for (OrderItem item : order.getOrderItems()) {
            Product product = item.getProduct();
            product.setStock(product.getStock() + item.getQuantity());
            productRepository.save(product);
        }

        orderRepository.save(order);
    }

    /**
     * Nghiệp vụ hủy đơn hàng bởi Quản lý (Manager).
     * Quản lý có thể hủy đơn hàng PENDING hoặc CONFIRMED.
     */
    @Transactional
    public void cancelOrderByManager(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new CustomException("Không tìm thấy đơn hàng có ID: " + orderId));

        if ("DELIVERED".equalsIgnoreCase(order.getStatus()) || "CANCELLED".equalsIgnoreCase(order.getStatus())) {
            throw new CustomException("Đơn hàng đã hoàn tất hoặc đã hủy, không thể thay đổi.");
        }

        order.setStatus("CANCELLED");

        // Hoàn tồn kho
        for (OrderItem item : order.getOrderItems()) {
            Product product = item.getProduct();
            product.setStock(product.getStock() + item.getQuantity());
            productRepository.save(product);
        }

        orderRepository.save(order);
    }

    /**
     * Lấy danh sách lịch sử đơn hàng của người dùng.
     */
    public List<Order> getOrderHistory(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new CustomException("Không tìm thấy người dùng."));
        return orderRepository.findByUserOrderByOrderDateDesc(user);
    }
}
