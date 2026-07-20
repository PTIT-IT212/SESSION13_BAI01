package com.re.Smart_E_Shop.repository;

import com.re.Smart_E_Shop.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository xử lý các thao tác dữ liệu với thực thể AuditLog.
 */
@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    /**
     * Lấy các log liên quan đến một bản ghi thực thể cụ thể.
     */
    List<AuditLog> findByEntityNameAndEntityIdOrderByActionTimeDesc(String entityName, Long entityId);
}
