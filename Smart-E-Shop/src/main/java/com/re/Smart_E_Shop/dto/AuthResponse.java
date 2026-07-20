package com.re.Smart_E_Shop.dto;

import lombok.*;
import java.util.List;

/**
 * DTO phản hồi khi xác thực đăng nhập thành công.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String token;
    @Builder.Default
    private String tokenType = "Bearer";
    private String email;
    private String username;
    private List<String> roles;
}
