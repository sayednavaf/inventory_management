package com.aspire.inventorymanagement.service;

import java.util.List;
import com.aspire.inventorymanagement.service.dto.ProductRequestDTO;
import com.aspire.inventorymanagement.service.dto.ProductResponseDTO;

public interface ProductService {

    Long createProduct(ProductRequestDTO productRequestDTO);

    ProductResponseDTO getProduct(Long productId);

    List<ProductResponseDTO> getProducts();

    ProductResponseDTO updateProduct(Long productId, ProductRequestDTO productRequestDTO);

    void deleteProduct(Long productId);

    List<ProductResponseDTO> getProductsByLocation(String location);

    ProductResponseDTO updateLocation(Long productId, String location);
}
