package com.example.demo;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class PhoneCreateDTO {
    private String brand;
    private String model;
    private BigDecimal price;
    private Integer ram;            
    private String color;
}