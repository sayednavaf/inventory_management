package com.aspire.inventorymanagement.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.aspire.inventorymanagement.exceptions.ProductNotFoundException;
import com.aspire.inventorymanagement.repository.ProductEntityRepository;
import com.aspire.inventorymanagement.repository.entity.ProductEntity;
import com.aspire.inventorymanagement.service.ProductService;
import com.aspire.inventorymanagement.service.dto.ProductRequestDTO;
import com.aspire.inventorymanagement.service.dto.ProductResponseDTO;
import com.aspire.inventorymanagement.service.mapper.ProductMapper;

@Service
public class ProductServiceImpl implements ProductService {
	private final ProductMapper productMapper;
	private final ProductEntityRepository productEntityRepository;

	public ProductServiceImpl(ProductMapper productMapper, ProductEntityRepository productEntityRepository) {
		super();
		this.productMapper = productMapper;
		this.productEntityRepository = productEntityRepository;
	}

	@Override
	public Long createProduct(ProductRequestDTO productRequestDTO) {
		ProductEntity entity = productMapper.toEntity(productRequestDTO);
        ProductEntity saved = productEntityRepository.save(entity);
        return saved.getInventoryId();
		
	}

	@Override
	public ProductResponseDTO getProduct(Long productId) {
		 ProductEntity entity = productEntityRepository.findById(productId).orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + productId));
	        return productMapper.toDTO(entity);
	}

	@Override
	public List<ProductResponseDTO> getProducts() {
		  return productEntityRepository.findAll()
	                .stream()
	                .map(productMapper::toDTO)
	                .collect(Collectors.toList());
	}

	@Override
	public ProductResponseDTO updateProduct(Long productId, ProductRequestDTO productRequestDTO) {
		 ProductEntity entity = productEntityRepository.findById(productId)
	                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + productId));

	       
	        entity.setProductName(productRequestDTO.getProductName());
	        entity.setProductCode(productRequestDTO.getProductCode());
	        entity.setCategory(productRequestDTO.getCategory());
	        entity.setQuantity(productRequestDTO.getQuantity());
	        entity.setProductPrice(productRequestDTO.getProductPrice());
	        entity.setSupplierName(productRequestDTO.getSupplierName());
	        entity.setLocation(productRequestDTO.getLocation());
	        entity.setStatus(productRequestDTO.getStatus());

	        ProductEntity updated = productEntityRepository.save(entity);
	        return productMapper.toDTO(updated);
	}

	@Override
	public void deleteProduct(Long productId) {
		 if (!productEntityRepository.existsById(productId)) {
	            throw new ProductNotFoundException("Product not found with id: " + productId);
	        }
		
	}

	@Override
	public List<ProductResponseDTO> getProductsByLocation(String location) {
		 List<ProductEntity> entities = productEntityRepository.findByLocation(location);
	        return entities.stream()
	                .map(productMapper::toDTO)
	                .collect(Collectors.toList());
	}

	@Override
	public ProductResponseDTO updateLocation(Long productId, String location) {
		ProductEntity entity = productEntityRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + productId));
        entity.setLocation(location);
        ProductEntity updated = productEntityRepository.save(entity);
        return productMapper.toDTO(updated);
    }

	
	

}
