package com.aspire.inventorymanagement.service.mapper;

import org.springframework.stereotype.Component;

import com.aspire.inventorymanagement.repository.entity.ProductEntity;
import com.aspire.inventorymanagement.service.dto.ProductRequestDTO;
import com.aspire.inventorymanagement.service.dto.ProductResponseDTO;

@Component
public class ProductMapper {

    public ProductEntity toEntity(ProductRequestDTO productRequestDTO) {
        if (productRequestDTO == null) {
            return null; 
        }
        ProductEntity productEntity = new ProductEntity();
        productEntity.setProductName(productRequestDTO.getProductName());
        productEntity.setProductCode(productRequestDTO.getProductCode());
        productEntity.setProductPrice(productRequestDTO.getProductPrice());
        productEntity.setCategory(productRequestDTO.getCategory());
        productEntity.setQuantity(productRequestDTO.getQuantity());
        productEntity.setSupplierName(productRequestDTO.getSupplierName());
        productEntity.setLocation(productRequestDTO.getLocation());
        productEntity.setStatus(productRequestDTO.getStatus());
        return productEntity;
    }

    public ProductResponseDTO toDTO(ProductEntity productEntity) {
        if (productEntity == null) {
            return null; 
        }
        ProductResponseDTO productResponseDTO = new ProductResponseDTO();
        productResponseDTO.setInventoryId(productEntity.getInventoryId());
        productResponseDTO.setProductName(productEntity.getProductName());
        productResponseDTO.setProductCode(productEntity.getProductCode());
        productResponseDTO.setCategory(productEntity.getCategory());
        productResponseDTO.setLocation(productEntity.getLocation());
        productResponseDTO.setProductPrice(productEntity.getProductPrice());
        productResponseDTO.setQuantity(productEntity.getQuantity());
        productResponseDTO.setSupplierName(productEntity.getSupplierName());
        productResponseDTO.setStatus(productEntity.getStatus());
        return productResponseDTO;
    }
}
