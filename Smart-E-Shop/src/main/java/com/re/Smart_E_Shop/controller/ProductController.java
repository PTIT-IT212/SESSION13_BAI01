package com.re.Smart_E_Shop.controller;

import com.re.Smart_E_Shop.dto.ProductDto;
import com.re.Smart_E_Shop.entity.Product;
import com.re.Smart_E_Shop.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controller cung cấp các API quản lý thiết bị sản phẩm cho cả khách hàng và quản trị viên.
 */
@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * API xem danh sách các sản phẩm đang bán (Public).
     */
    @GetMapping("/api/v1/public/products")
    public ResponseEntity<List<Product>> getAllActiveProducts() {
        List<Product> products = productService.getAllActiveProducts();
        return ResponseEntity.ok(products);
    }

    /**
     * API xem thông tin chi tiết một sản phẩm đang bán (Public).
     */
    @GetMapping("/api/v1/public/products/{id}")
    public ResponseEntity<Product> getActiveProductById(@PathVariable Long id) {
        Product product = productService.getActiveProductById(id);
        return ResponseEntity.ok(product);
    }

    /**
     * API thêm sản phẩm mới (Yêu cầu quyền STAFF hoặc MANAGER).
     */
    @PostMapping("/api/v1/admin/products")
    public ResponseEntity<Product> createProduct(@Valid @RequestBody ProductDto dto) {
        Product product = productService.createProduct(dto);
        return ResponseEntity.ok(product);
    }

    /**
     * API cập nhật thông tin sản phẩm (Yêu cầu quyền STAFF hoặc MANAGER).
     */
    @PutMapping("/api/v1/admin/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductDto dto) {
        Product product = productService.updateProduct(id, dto);
        return ResponseEntity.ok(product);
    }

    /**
     * API xóa mềm sản phẩm (Yêu cầu quyền STAFF hoặc MANAGER).
     */
    @DeleteMapping("/api/v1/admin/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Xóa mềm sản phẩm thành công!");
    }
}
