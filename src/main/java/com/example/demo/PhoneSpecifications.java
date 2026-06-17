package com.example.demo;

import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class PhoneSpecifications {
    public static Specification<Phone> hasBrand(String brand) {
        return (root, query, criteriaBuilder) ->
                brand == null ? criteriaBuilder.conjunction() : criteriaBuilder.like(criteriaBuilder.lower(root.get("brand")), "%" + brand.toLowerCase() + "%");
    }

    public static Specification<Phone> hasColor(String color) {
        return (root, query, criteriaBuilder) ->
                color == null ? criteriaBuilder.conjunction() : criteriaBuilder.like(criteriaBuilder.lower(root.get("color")), "%" + color.toLowerCase() + "%");
    }

    public static Specification<Phone> hasMaxPrice(BigDecimal maxPrice){
        return (root,query,criteriaBuilder)->
                maxPrice==null ? criteriaBuilder.conjunction() : criteriaBuilder.lessThanOrEqualTo(root.get("price"),maxPrice);
    }
}
