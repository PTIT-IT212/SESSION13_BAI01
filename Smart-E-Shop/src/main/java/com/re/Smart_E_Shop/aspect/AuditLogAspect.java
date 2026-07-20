package com.re.Smart_E_Shop.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.re.Smart_E_Shop.entity.AuditLog;
import com.re.Smart_E_Shop.entity.Product;
import com.re.Smart_E_Shop.entity.User;
import com.re.Smart_E_Shop.repository.AuditLogRepository;
import com.re.Smart_E_Shop.repository.ProductRepository;
import com.re.Smart_E_Shop.repository.UserRepository;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

/**
 * Aspect tự động ghi vết thay đổi sản phẩm (CREATE, UPDATE, DELETE) bất đồng bộ.
 */
@Aspect
@Component
public class AuditLogAspect {

    private final AuditLogRepository auditLogRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ObjectMapper objectMapper;

    public AuditLogAspect(AuditLogRepository auditLogRepository,
                          UserRepository userRepository,
                          ProductRepository productRepository,
                          ObjectMapper objectMapper) {
        this.auditLogRepository = auditLogRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.objectMapper = objectMapper;
    }

    /**
     * Ghi vết hành động Thêm sản phẩm mới.
     */
    @Around("execution(* com.re.Smart_E_Shop.service.ProductService.createProduct(..))")
    public Object logCreate(ProceedingJoinPoint joinPoint) throws Throwable {
        Object result = joinPoint.proceed();
        Product product = (Product) result;
        
        // Chạy bất đồng bộ để tránh làm chậm luồng nghiệp vụ của nhân viên
        CompletableFuture.runAsync(() -> {
            try {
                String newValue = objectMapper.writeValueAsString(product);
                saveLog("CREATE", null, newValue, product.getId());
            } catch (Exception e) {
                // Log lỗi nếu serialization thất bại (trong thực tế dùng Logger)
            }
        });

        return result;
    }

    /**
     * Ghi vết hành động Cập nhật thông tin sản phẩm.
     */
    @Around("execution(* com.re.Smart_E_Shop.service.ProductService.updateProduct(..))")
    public Object logUpdate(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        Long id = (Long) args[0];
        
        // Lấy trạng thái sản phẩm trước khi update
        Product oldProduct = productRepository.findById(id).orElse(null);
        String oldValue = oldProduct != null ? objectMapper.writeValueAsString(oldProduct) : null;

        Object result = joinPoint.proceed();
        Product newProduct = (Product) result;

        CompletableFuture.runAsync(() -> {
            try {
                String newValue = objectMapper.writeValueAsString(newProduct);
                saveLog("UPDATE", oldValue, newValue, newProduct.getId());
            } catch (Exception e) {
                // Handle serialization error
            }
        });

        return result;
    }

    /**
     * Ghi vết hành động Xóa mềm sản phẩm.
     */
    @Around("execution(* com.re.Smart_E_Shop.service.ProductService.deleteProduct(..))")
    public Object logDelete(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        Long id = (Long) args[0];

        // Lấy trạng thái sản phẩm trước khi xóa mềm
        Product oldProduct = productRepository.findById(id).orElse(null);
        String oldValue = oldProduct != null ? objectMapper.writeValueAsString(oldProduct) : null;

        Object result = joinPoint.proceed();

        CompletableFuture.runAsync(() -> {
            try {
                // Trạng thái sản phẩm sau khi xóa mềm (active = false)
                Product deletedProduct = productRepository.findById(id).orElse(null);
                String newValue = deletedProduct != null ? objectMapper.writeValueAsString(deletedProduct) : null;
                saveLog("DELETE", oldValue, newValue, id);
            } catch (Exception e) {
                // Handle serialization error
            }
        });

        return result;
    }

    /**
     * Hàm lưu log nghiệp vụ bất đồng bộ.
     */
    private void saveLog(String actionType, String oldValue, String newValue, Long entityId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Long userId = 0L; // ID mặc định nếu là hệ thống hoặc chưa đăng nhập

        if (auth != null && auth.isAuthenticated()) {
            String email = auth.getName();
            User user = userRepository.findByEmail(email).orElse(null);
            if (user != null) {
                userId = user.getId();
            }
        }

        AuditLog log = AuditLog.builder()
                .userId(userId)
                .actionType(actionType)
                .entityName("PRODUCTS")
                .entityId(entityId)
                .oldValue(oldValue)
                .newValue(newValue)
                .actionTime(LocalDateTime.now())
                .build();

        auditLogRepository.save(log);
    }
}
