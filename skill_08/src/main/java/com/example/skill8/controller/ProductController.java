
package com.example.skill8.controller;

import com.example.skill8.model.Product;
import com.example.skill8.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

 private final ProductRepository repo;

 public ProductController(ProductRepository repo){
  this.repo = repo;
 }

 @GetMapping("/category/{category}")
 public List<Product> getByCategory(@PathVariable String category){
  return repo.findByCategory(category);
 }

 @GetMapping("/filter")
 public List<Product> filter(@RequestParam double min,@RequestParam double max){
  return repo.findByPriceBetween(min,max);
 }

 @GetMapping("/sorted")
 public List<Product> sorted(){
  return repo.findAllSortedByPrice();
 }

 @GetMapping("/expensive/{price}")
 public List<Product> expensive(@PathVariable double price){
  return repo.findExpensive(price);
 }

 @PostMapping
 public Product add(@RequestBody Product p){
  return repo.save(p);
 }
}
