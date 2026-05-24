package com.it211_ss08_01;

import com.it211_ss08_01.model.entity.Product;
import com.it211_ss08_01.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class It211Ss0801Application {

    public static void main(String[] args) {
        SpringApplication.run(It211Ss0801Application.class, args);
    }
    @Bean
    CommandLineRunner init(ProductRepository repo){
        return args -> {

            Product p = new Product();

            p.setSku("IPHONE15");
            p.setName("iPhone 15");
            p.setQuantity(100);
            p.setPrice(25000000.0);

            repo.save(p);
        };
    }

}
