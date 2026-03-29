package com.example.demo.entity;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table()
public class product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double price;
    private String description;
    private Double rating=0.0;
    private String seller;
    private Integer stock;
    private Integer numOfReviews=0;
    private String Category;
    

    public String getCategory() {
        return this.Category;
    }

    public void setCategory(String Category) {
        this.Category = Category;
    }

    public List<productimage> getImage() {
        return this.image;
    }

    public void setImage(List<productimage> image) {
        this.image = image;
    }
   
    public List<productreview> getReviews() {
        return this.reviews;
    }

    public void setReviews(List<productreview> reviews) {
        this.reviews = reviews;
    }
    @OneToMany(
        cascade = CascadeType.ALL, orphanRemoval = true
    )
    @JoinColumn(name="product_id")
    private  List<productimage> image;
      @OneToMany(
        cascade = CascadeType.ALL, orphanRemoval = true

    )
    @JoinColumn(name = "product_id")
    private  List<productreview>  reviews;


    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return this.price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRating() {
        return this.rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getSeller() {
        return this.seller;
    }

    public void setSeller(String seller) {
        this.seller = seller;
    }

    public Integer getStock() {
        return this.stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getNumOfReviews() {
        return this.numOfReviews;
    }

    public void setNumOfReviews(Integer numOfReviews) {
        this.numOfReviews = numOfReviews;
    }

    public product() {
        super();
    }

    // public product(Long id, String name, Double price, String description, Double rating, String seller,String Category, Integer stock, Integer numOfReviews,List<String> images) {
    //     this.id = id;
    //     this.name = name;
    //     this.price = price;
    //     this.description = description;
    //     this.rating = rating;
    //     this.seller = seller;
    //     this.stock = stock;
    //     this.numOfReviews = numOfReviews;
    //     this.Category=Category;
    //     this.image=images.stream().map(url -> new productimage(url,this)).collect(Collectors.toList());
    // }
    public product(Long id, String name, Double price, String description,
               String category, Double rating, String seller,
               Integer stock, List<productimage> images) {
    this.id = id;
    this.name = name;
    this.price = price;
    this.description = description;
    this.Category = category;
    this.rating = rating;
    this.seller = seller;
    this.stock = stock;
    this.numOfReviews = 0;
    this.image = images;
}


    
}
