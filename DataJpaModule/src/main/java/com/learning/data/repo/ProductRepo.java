package com.learning.data.repo;

import com.learning.data.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;


@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
    List<Product> findByTitle(String title);
    List<Product> findByCreatedAtAfter(LocalDateTime after);

    List<Product> findByCreatedAtBefore(LocalDateTime before);

    List<Product> findByCreatedAtBetween(LocalDateTime after, LocalDateTime before);
    List<Product> findByQuantityGreaterThanOrPriceLessThan(Integer quantity, Integer price);


    List<Product> findByTitleOrderByPrice(String s);
}
