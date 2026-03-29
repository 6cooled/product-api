package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Entity
public class productreview {
    public productreview(){
        super();
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    

    @Min(value = 1)
    @Max(value =5)
    private Double rating;
    private String comment;
       

    @ManyToOne()
    @JoinColumn(name = "product_id")
    // @JsonIgnore
    private product product;

    public Long getId() {
        return this.Id;
    }

    public void setId(Long Id) {
        this.Id = Id;
    }

    public Double getRating() {
        return this.rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getComment() {
        return this.comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }


    public productreview(Long Id, Double rating, String comment) {

        this.Id = Id;
        this.rating = rating;
        this.comment = comment;
    }
   
    public product getProduct() {
        return this.product;
    }

    public void setProduct(product product) {
        this.product = product;
    }

  
}
