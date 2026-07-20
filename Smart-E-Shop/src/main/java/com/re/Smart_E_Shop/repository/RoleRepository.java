package com.re.Smart_E_Shop.repository;

import com.re.Smart_E_Shop.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository xử lý các thao tác dữ liệu với thực thể Role.
 */
@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    /**
     * Tìm kiếm vai trò theo tên vai trò.
     */
    Optional<Role> findByName(String name);
}
