package com.aspire.inventorymanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.aspire.inventorymanagement.service.ProductService;
import com.aspire.inventorymanagement.service.dto.ProductRequestDTO;
import com.aspire.inventorymanagement.service.dto.ProductResponseDTO;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@PostMapping
	public ResponseEntity<Long> createProduct(@RequestBody ProductRequestDTO productRequestDTO) {
		Long productId = productService.createProduct(productRequestDTO);
		return ResponseEntity.ok(productId);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ProductResponseDTO> getProduct(@PathVariable Long id) {
		ProductResponseDTO product = productService.getProduct(id);
		return ResponseEntity.ok(product);
	}

	@GetMapping
	public ResponseEntity<List<ProductResponseDTO>> getProducts() {
		List<ProductResponseDTO> products = productService.getProducts();
		return ResponseEntity.ok(products);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable Long id,
			@RequestBody ProductRequestDTO productRequestDTO) {
		ProductResponseDTO updated = productService.updateProduct(id, productRequestDTO);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
		productService.deleteProduct(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/location/{location}")
	public ResponseEntity<List<ProductResponseDTO>> getProductsByLocation(@PathVariable String location) {
		List<ProductResponseDTO> products = productService.getProductsByLocation(location);
		return ResponseEntity.ok(products);
	}

	@PatchMapping("/{id}/location")
	public ResponseEntity<ProductResponseDTO> updateLocation(@PathVariable Long id, @RequestParam String location) {
		ProductResponseDTO updated = productService.updateLocation(id, location);
		return ResponseEntity.ok(updated);
	}
}
