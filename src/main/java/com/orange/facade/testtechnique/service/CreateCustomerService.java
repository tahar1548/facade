package com.orange.facade.testtechnique.service;

import com.orange.facade.model.CustomerApiResponse;
import com.orange.facade.model.CustomerDTO;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;

import static com.orange.facade.testtechnique.utils.IdUtils.generateIdInternet;
import static com.orange.facade.testtechnique.utils.IdUtils.generateIdMobile;

@Service
@Data
@RequiredArgsConstructor
public class CreateCustomerService {
    private final Validator validator;
     public CustomerApiResponse createCustomer(CustomerDTO customerDTO) {
//         Set<ConstraintViolation<CustomerDTO>> violations = validator.validate(customerDTO);
//         if (!violations.isEmpty()) {
//             throw new ConstraintViolationException(violations);
//         }
//         if (customerDTO.getLastname() != null) {
//             customerDTO.setLastname(customerDTO.getLastname().toUpperCase());
//         }
         CustomerApiResponse customerApiResponse = new CustomerApiResponse();
         switch (customerDTO.getContractType()){
             case HOME -> customerApiResponse.setIdInternet(generateIdInternet());
             case MOBILE ->  customerApiResponse.setIdMobile(generateIdMobile().intValue());
             case OPEN ->  {
                 customerApiResponse.setIdInternet(generateIdInternet());
                 customerApiResponse.setIdMobile(generateIdMobile().intValue());
             }
         }
         return customerApiResponse;
     }





}
