package com.re.Smart_E_Shop.exception;

/**
 * Ngoại lệ tùy chỉnh phục vụ các lỗi logic nghiệp vụ.
 */
public class CustomException extends RuntimeException {
    public CustomException(String message) {
        super(message);
    }
}
