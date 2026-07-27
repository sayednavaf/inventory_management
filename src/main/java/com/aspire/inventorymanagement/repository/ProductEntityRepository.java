package com.aspire.inventorymanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aspire.inventorymanagement.repository.entity.ProductEntity;

@Repository
public interface ProductEntityRepository extends JpaRepository<ProductEntity, Long>{

	List<ProductEntity> findByLocation(String location);

}
