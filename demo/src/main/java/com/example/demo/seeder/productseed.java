package com.example.demo.seeder;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.entity.product;
import com.example.demo.entity.productimage;
import com.example.demo.repository.Productrepo;
@Component
public class productseed implements CommandLineRunner {
    @Autowired
    private Productrepo productrepo;

    @Override
    public void run(String... args) throws Exception{
        if(productrepo.count()==0){
   List<product> demo = List.of(
  new product(null, "Apple iPhone 15", 799.0, "SmartPhone with A16 Chip", "Phones", 4.8, "Amazon", 5, List.of(new productimage("iphone15-img","/products/1.jpg"))),
new product(null, "Samsung Galaxy S23", 749.0, "Flagship Android with Snapdragon 8 Gen 2", "Phones", 4.7, "Flipkart", 8, List.of(new productimage("samsumg-img","/products/2.jpg"))),
new product(null, "Dell XPS 13", 1199.0, "Ultrabook with Intel i7 and 16GB RAM", "Laptops", 4.6, "Amazon", 3, List.of(new productimage("dell-img","/products/3.jpg"))),
new product(null, "Sony WH-1000XM5", 349.0, "Noise Cancelling Wireless Headphones", "Audio", 4.9, "Croma", 10, List.of(new productimage("headphone-img","/products/4.jpg"))),
new product(null, "Apple MacBook Air M2", 999.0, "Lightweight laptop with M2 chip", "Laptops", 4.8, "Amazon", 4, List.of(new productimage("apple-img","/products/5.jpg"))),
new product(null, "Canon EOS R50", 679.0, "Mirrorless Camera with 24MP sensor", "Cameras", 4.5, "Reliance Digital", 2, List.of(new productimage("camer-img","/products/6.jpg"))),
new product(null, "OnePlus 11", 699.0, "Flagship killer with Snapdragon 8 Gen 2", "Phones", 4.6, "Amazon", 6, List.of(new productimage("speaker-img","/products/7.jpg"))),
new product(null, "JBL Flip 6", 129.0, "Portable Bluetooth Speaker", "Audio", 4.4, "Flipkart", 12, List.of(new productimage("speaker-img","/products/8.jpg"))),
new product(null, "HP Envy x360", 899.0, "2-in-1 Laptop with Ryzen 7", "Laptops", 4.7, "Amazon", 5, List.of(new productimage("laptop-img","/products/9.jpg"))),
new product(null, "Google Pixel 7", 649.0, "Clean Android experience with Tensor chip", "Phones", 4.5, "Flipkart", 7, List.of(new productimage("andriod-img","/products/10.jpg")))
);
            productrepo.saveAll(demo);
            System.out.println("seeded demo products");
        }
        else{
              System.out.println("product aldready existing skitp this");
        }

    }

    
}