package com.example.demo.entity;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class productimage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String publicId;
    private String url;
    public productimage(String publicId, String url) {
    this.url = url;
     this.publicId = publicId;
}

    public Long getId() {
        return this.Id;
    }

    public void setId(Long Id) {
        this.Id = Id;
    }

    public String getPublicId() {
        return this.publicId;
    }

    public void setPublicId(String publicId) {
        this.publicId = publicId;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public productimage(Long Id, String publicId, String url) {
        this.Id = Id;
        this.publicId = publicId;
        this.url = url;
    }
       @ManyToOne()
    @JoinColumn(name = "product_id")
    private product product;
    public productimage(String url,product product){
      this.url="/uploads"+url;
      this.publicId=url;
      this.product=product;
    }
    public productimage(){
        super();
    }
  
} 
