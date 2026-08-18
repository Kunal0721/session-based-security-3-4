package com.security.simpleWorkSecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.security.simpleWorkSecurity.entity.Products;

@Repository
public interface ProductRepository extends JpaRepository<Products, Long> {

}
