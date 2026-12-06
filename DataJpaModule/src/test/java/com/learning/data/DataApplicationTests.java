package com.learning.data;

import com.learning.data.entities.Product;
import com.learning.data.repo.ProductRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.sql.SQLOutput;
import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
class DataApplicationTests {

	@Autowired
    ProductRepo productRepo;

	@Test
	void contextLoads() {
	}

	@Test
	void ProductRepoTest() {

		Product product = Product.builder()
				.sku("5 star")
				.title("5 star")
				.price(BigDecimal.valueOf(125.45))
				.createdAt(LocalDateTime.now())
				.updatedAt(LocalDateTime.now())
				.quantity(10)
				.build();

		Product savedProduct = productRepo.save(product);
		System.out.println("Product is saved into the database");
	}

	void getRepo(){
		List<Product> entities = productRepo.findByTitle("Pepsi");
		System.out.println(entities);
	}


}
