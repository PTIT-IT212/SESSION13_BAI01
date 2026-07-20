package com.re.Smart_E_Shop.repository;

import com.re.Smart_E_Shop.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository xử lý các thao tác dữ liệu với thực thể User.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Tìm kiếm người dùng qua Email.
     * Sử dụng @EntityGraph để lấy kèm danh sách Roles trong duy nhất 1 câu SQL, tránh lỗi N+1 Query.
     */
    @EntityGraph(attributePaths = {"roles"})
    Optional<User> findByEmail(String email);

    /**
     * Tìm kiếm người dùng qua Username.
     */
    @EntityGraph(attributePaths = {"roles"})
    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
