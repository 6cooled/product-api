package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.productdto;
import com.example.demo.dto.productimagedto;
import com.example.demo.dto.productreviewdto;
import com.example.demo.entity.product;
import com.example.demo.entity.productreview;
import com.example.demo.repository.Productrepo;
import com.example.demo.repository.productreviewrepo;
import com.example.demo.spec.specification;


@RestController
@RequestMapping("/api/user")
public class productcontroller {
    @Autowired
    private Productrepo productrepo;
	@Autowired
	private productreviewrepo productreviewrepo;

    @GetMapping()
    public Map<String, Object> getallproducts(@RequestParam (defaultValue = "0") int page,@RequestParam (defaultValue = "5")int size){
       Pageable pageable= PageRequest.of(page,size);
       Page<product> products=productrepo.findAll(pageable);
       List<productdto> productdtos = products.stream().map( this::convertToDto ).collect(Collectors.toList());
       Map<String,Object> response= new HashMap<>();
      /* response.put("products",products.getContent()); */ 
	   response.put("products",productdtos);
       response.put("totalproducts", products.getTotalElements());
       return response;      
    }

    	
	
	public productdto convertToDto(product product) {
		productdto dto = new productdto();
		dto.setId(product.getId());
		dto.setName(product.getName());
		dto.setPrice(product.getPrice());
		dto.setDescription(product.getDescription());
		dto.setRatings(product.getRating());
		dto.setCategory(product.getCategory());
		dto.setSeller(product.getSeller());
		dto.setStock(product.getStock());
		dto.setNumOfReviews(product.getNumOfReviews());
		
		List<productreviewdto>  reviewDtos = product.getReviews().stream().map(review -> {
			productreviewdto reviewDto = new productreviewdto();
			reviewDto.setProductId(product.getId());
			reviewDto.setComment(review.getComment());
			reviewDto.setRating(review.getRating().doubleValue());
			return reviewDto;
		}).collect(Collectors.toList());
		
		dto.setReviews(reviewDtos);
		
		List<productimagedto>  imageDtos = product.getImage().stream().map(image -> {
			productimagedto imageDto = new productimagedto(image.getPublicId());
			return imageDto;
		}).collect(Collectors.toList());
		
		dto.setImages(imageDtos);
		return dto;
	}
    @GetMapping("/{id}")
    
    public product getproductbyid(@PathVariable Long id){
        return productrepo.findById(id).orElseThrow(() ->new RuntimeException("product not found"+id));

    }
    @GetMapping("/search")
    public List<product> searchProducts(@RequestParam(required = false) String Category,@RequestParam(required = false) Double minprice,@RequestParam(required = false)  Double maxprice,@RequestParam(required = false)  String keyword,@RequestParam(required = false) Double rating){
     Specification<product> spec =   Specification.where(specification.hasCategory(Category))
                                                .and(specification.priceBetween(minprice, maxprice))
                                                .and(specification.hasNameOrDescriptionLike(keyword))
                                                .and(specification.ratingGreaterThan(rating));

     return productrepo.findAll(spec);
    }
	public void addReview(productreviewdto review){
	product product=productrepo.findById(review.getProductId()).orElseThrow(() -> new RuntimeException());
	productreview proreview=new productreview();
	proreview.setComment(review.getComment());
	proreview.setRating(review.getRating());
	proreview.setProduct(product);
	productreviewrepo.save(proreview);

	}

}    
