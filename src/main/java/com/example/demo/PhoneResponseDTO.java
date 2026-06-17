package com.example.demo;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Getter
@Setter
public class PhoneResponseDTO {
    private Long id;
    private String brand;
    private String model;
    private BigDecimal price;
    private Integer ram;            
    private String color;
}