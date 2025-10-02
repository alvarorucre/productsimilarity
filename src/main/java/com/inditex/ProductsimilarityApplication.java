package com.inditex;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = "com.inditex")
@EnableFeignClients
public class ProductsimilarityApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductsimilarityApplication.class, args);
	}

}
