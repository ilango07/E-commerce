package com.ilango.ecom_proj.Repository;

import com.ilango.ecom_proj.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {
}