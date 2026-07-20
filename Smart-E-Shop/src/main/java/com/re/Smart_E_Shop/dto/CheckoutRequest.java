package com.re.Smart_E_Shop.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;
import java.util.List;

/**
 * DTO chứa thông tin thanh toán đơn hàng.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CheckoutRequest {

    @NotBlank(message = "Địa chỉ giao hàng không được để trống")
    private String shippingAddress;

    @NotEmpty(message = "Giỏ hàng thanh toán không được rỗng")
    @Valid
    private List<OrderItemRequest> items;
}
