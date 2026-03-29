package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.productreviewdto;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("api/user/product")


public class productreviewcontroller {
    @Autowired
    private productcontroller Productcontroller;
    @PostMapping()

    public ResponseEntity<?>   addReview(@RequestBody @Valid productreviewdto productreview){
     Productcontroller.addReview(productreview);
     return ResponseEntity.status(HttpStatus.CREATED).body("review added");

    }
    
}
