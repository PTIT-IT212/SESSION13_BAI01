package com.re.Smart_E_Shop.service;

import com.re.Smart_E_Shop.dto.ProductDto;
import com.re.Smart_E_Shop.entity.Product;
import com.re.Smart_E_Shop.exception.CustomException;
import com.re.Smart_E_Shop.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * Service xử lý các logic nghiệp vụ liên quan đến sản phẩm (CRUD, Soft Delete).
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Lấy danh sách sản phẩm đang kinh doanh (Public).
     */
    public List<Product> getAllActiveProducts() {
        return productRepository.findByActiveTrue();
    }

    /**
     * Lấy chi tiết sản phẩm đang kinh doanh.
     */
    public Product getActiveProductById(Long id) {
        return productRepository.findById(id)
                .filter(Product::isActive)
                .orElseThrow(() -> new CustomException("Không tìm thấy sản phẩm có ID: " + id));
    }

    /**
     * Thêm sản phẩm mới (Staff/Manager).
     */
    @Transactional
    public Product createProduct(ProductDto dto) {
        Product product = Product.builder()
                .name(dto.getName())
                .category(dto.getCategory())
                .price(dto.getPrice())
                .stock(dto.getStock())
                .active(true)
                .build();
        return productRepository.save(product);
    }

    /**
     * Cập nhật thông tin sản phẩm (Staff/Manager).
     */
    @Transactional
    public Product updateProduct(Long id, ProductDto dto) {
        Product product = getActiveProductById(id); // Chỉ cập nhật sản phẩm đang active
        
        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        
        return productRepository.save(product);
    }

    /**
     * Xóa mềm sản phẩm (Staff/Manager).
     */
    @Transactional
    public void deleteProduct(Long id) {
        Product product = getActiveProductById(id);
        product.setActive(false); // Đánh dấu xóa mềm
        productRepository.save(product);
    }
}
