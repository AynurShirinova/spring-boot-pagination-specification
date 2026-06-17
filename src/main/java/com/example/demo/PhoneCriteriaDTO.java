package com.example.demo;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class PhoneCriteriaDTO {
    private String brand;
    private String color;
    private BigDecimal maxPrice;
}