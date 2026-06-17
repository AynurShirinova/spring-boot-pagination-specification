package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
@RequiredArgsConstructor
@Service
public class PhoneService {
    private final PhoneRepository phoneRepository;
    private final PhoneMapper phoneMapper;

    public Page<PhoneResponseDTO> getFilterPhones(PhoneCriteriaDTO criteria, Pageable pageable){
        Specification<Phone>spec=Specification.where(PhoneSpecifications.hasBrand(criteria.getBrand()))
                .and(PhoneSpecifications.hasColor(criteria.getColor()))
                .and(PhoneSpecifications.hasMaxPrice(criteria.getMaxPrice()));
        Page<Phone> phonePage=phoneRepository.findAll(spec,pageable);
        return phonePage.map(phoneMapper::toDto);
    }
    public PhoneResponseDTO savePhone(PhoneCreateDTO createDTO) {
        Phone phone = phoneMapper.toEntity(createDTO);
        Phone savedPhone = phoneRepository.save(phone);
        return phoneMapper.toDto(savedPhone);
    }
}
