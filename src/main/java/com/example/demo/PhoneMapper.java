package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class PhoneMapper {

    public PhoneResponseDTO toDto(Phone phone) {
        if (phone == null) return null;

        PhoneResponseDTO dto = new PhoneResponseDTO();
        dto.setId(phone.getId());
        dto.setBrand(phone.getBrand());
        dto.setModel(phone.getModel());
        dto.setPrice(phone.getPrice());
        dto.setRam(phone.getRam());
        dto.setColor(phone.getColor());
        return dto;
    }
    public Phone toEntity(PhoneCreateDTO dto) {
        if (dto == null) return null;

        Phone phone = new Phone();
        phone.setBrand(dto.getBrand());
        phone.setModel(dto.getModel());
        phone.setPrice(dto.getPrice());
        phone.setRam(dto.getRam());
        phone.setColor(dto.getColor());
        return phone;
    }
}