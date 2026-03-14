
package com.example.skill8.repository;

import com.example.skill8.model.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long>{

 List<Product> findByCategory(String category);

 List<Product> findByPriceBetween(double min,double max);

 @Query("SELECT p FROM Product p ORDER BY p.price ASC")
 List<Product> findAllSortedByPrice();

 @Query("SELECT p FROM Product p WHERE p.price > :price")
 List<Product> findExpensive(@Param("price") double price);

 @Query("SELECT p FROM Product p WHERE p.category = :category")
 List<Product> findCategoryJPQL(@Param("category") String category);
}
