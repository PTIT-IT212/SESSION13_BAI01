package com.re.Smart_E_Shop.repository;

import com.re.Smart_E_Shop.entity.Product;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Repository xử lý các thao tác dữ liệu với thực thể Product.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Tìm kiếm danh sách các sản phẩm đang được kinh doanh (active = true).
     */
    List<Product> findByActiveTrue();

    /**
     * Tìm kiếm sản phẩm bằng ID và khóa dòng bản ghi (Pessimistic Write Lock) để tránh race condition
     * cập nhật số lượng tồn kho đồng thời từ nhiều request thanh toán (Tránh lỗi Over-selling).
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM Product p WHERE p.id = :id AND p.active = true")
    Optional<Product> findProductByIdForUpdate(@Param("id") Long id);
}
