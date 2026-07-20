package com.re.Smart_E_Shop.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Thực thể biểu diễn vai trò của người dùng (Customer, Staff, Manager).
 */
@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name; // ROLE_CUSTOMER, ROLE_STAFF, ROLE_MANAGER

    @Column
    private String description;
}
