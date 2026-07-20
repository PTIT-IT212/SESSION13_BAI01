package com.re.Smart_E_Shop.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Thực thể lưu vết hoạt động chỉnh sửa dữ liệu của nhân viên.
 */
@Entity
@Table(name = "audit_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId; // ID của nhân viên kho / manager thực hiện thay đổi

    @Column(name = "action_type", nullable = false)
    private String actionType; // CREATE, UPDATE, DELETE

    @Column(name = "entity_name", nullable = false)
    private String entityName; // Ví dụ: PRODUCTS

    @Column(name = "entity_id", nullable = false)
    private Long entityId; // ID của sản phẩm bị tác động

    @Column(name = "old_value", columnDefinition = "TEXT")
    private String oldValue; // Giá trị cũ định dạng JSON

    @Column(name = "new_value", columnDefinition = "TEXT")
    private String newValue; // Giá trị mới định dạng JSON

    @Column(name = "action_time", nullable = false)
    private LocalDateTime actionTime;

    @PrePersist
    protected void onCreate() {
        actionTime = LocalDateTime.now();
    }
}
