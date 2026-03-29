package com.example.demo.spec;

import org.springframework.data.jpa.domain.Specification;

import com.example.demo.entity.product;

public class specification {
    public static Specification<product> hasCategory(String category) {
        return (root,query,cb) ->category == null ?null : cb.equal(root.get("Category"), category);
     

    }
    public static Specification<product> priceBetween(Double min, Double max) {
    return (root, query, cb) -> {

        if (min != null && max != null) {
            return cb.between(root.get("price"), min, max);
        }

        if (min != null) {
            return cb.greaterThanOrEqualTo(root.get("price"), min);
        }

        if (max != null) {
            return cb.lessThanOrEqualTo(root.get("price"), max);
        }
//    return cb.between(root.get("price"), min, max);
    return null;
    };
}






	// public static Specification<product> hasNameOrDescriptionLike(String keyword) {
	// 	return (root, query, cb) -> { 
	// 		if(keyword == null || keyword.isEmpty()) return null;
	// 		return cb.or(
	// 			cb.like(root.get("name"), "%"+keyword.toLowerCase()+"%"),
	// 			cb.like(root.get("description"), "%"+keyword.toLowerCase()+"%")
	// 			);
	// 	};
	// }
    public static Specification<product> hasNameOrDescriptionLike(String keyword) {
    return (root, query, cb) -> {
        if (keyword == null || keyword.trim().isEmpty()) return null;

        String pattern = "%" + keyword.toLowerCase() + "%";

        return cb.or(
            cb.like(cb.lower(root.get("name")), pattern),
            cb.like(cb.lower(root.get("description")), pattern)
        );
    };
}
     	public static Specification<product> ratingGreaterThan(Double rating) {
		return (root, query, cb) -> { 
               if (rating == null) return null;
 return cb.greaterThanOrEqualTo(root.get("rating"), rating);
			
		};
	}
        
    }
    

