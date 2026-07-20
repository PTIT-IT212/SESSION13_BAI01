package com.re.Smart_E_Shop.service;

import com.re.Smart_E_Shop.dto.AuthResponse;
import com.re.Smart_E_Shop.dto.LoginRequest;
import com.re.Smart_E_Shop.dto.RegisterRequest;
import com.re.Smart_E_Shop.entity.Role;
import com.re.Smart_E_Shop.entity.User;
import com.re.Smart_E_Shop.exception.CustomException;
import com.re.Smart_E_Shop.repository.RoleRepository;
import com.re.Smart_E_Shop.repository.UserRepository;
import com.re.Smart_E_Shop.security.JwtTokenProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service xử lý các nghiệp vụ đăng ký tài khoản, đăng nhập và xác thực.
 */
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;

    public AuthService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager,
                       JwtTokenProvider tokenProvider) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
    }

    /**
     * Nghiệp vụ đăng ký Khách hàng mới.
     * Tự động gán quyền ROLE_CUSTOMER.
     */
    @Transactional
    public String register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Tên đăng nhập đã tồn tại trên hệ thống.");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email đã được sử dụng trên hệ thống.");
        }

        // Tự động gán vai trò ROLE_CUSTOMER (tự động khởi tạo trong DB nếu chưa có)
        Role customerRole = roleRepository.findByName("ROLE_CUSTOMER")
                .orElseGet(() -> roleRepository.save(Role.builder()
                        .name("ROLE_CUSTOMER")
                        .description("Khách hàng mua sắm")
                        .build()));

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .fullName(request.getFullName())
                .password(passwordEncoder.encode(request.getPassword()))
                .active(true)
                .roles(Collections.singleton(customerRole))
                .build();

        userRepository.save(user);
        return "Đăng ký tài khoản thành công!";
    }

    /**
     * Nghiệp vụ đăng nhập hệ thống.
     * Xác thực thông tin qua AuthenticationManager và tạo JWT Token.
     */
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = tokenProvider.generateToken(authentication);

        List<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        return AuthResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .email(request.getEmail())
                .username(authentication.getName())
                .roles(roles)
                .build();
    }

    /**
     * Nghiệp vụ gán vai trò nhân sự (Manager Only).
     */
    @Transactional
    public void assignRole(Long userId, String roleName) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new CustomException("Không tìm thấy người dùng có ID: " + userId));

        // Chỉ cho phép gán vai trò STAFF hoặc MANAGER
        if (!"ROLE_STAFF".equalsIgnoreCase(roleName) && !"ROLE_MANAGER".equalsIgnoreCase(roleName)) {
            throw new CustomException("Vai trò yêu cầu không hợp lệ. Chỉ được chọn ROLE_STAFF hoặc ROLE_MANAGER.");
        }

        Role role = roleRepository.findByName(roleName.toUpperCase())
                .orElseGet(() -> roleRepository.save(Role.builder()
                        .name(roleName.toUpperCase())
                        .description("Tự động khởi tạo: " + roleName)
                        .build()));

        // Thiết lập vai trò mới (Xóa sạch vai trò cũ và gán vai trò này)
        user.getRoles().clear();
        user.getRoles().add(role);
        userRepository.save(user);
    }
}
