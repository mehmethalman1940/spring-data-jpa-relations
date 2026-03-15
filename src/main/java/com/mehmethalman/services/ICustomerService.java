package com.mehmethalman.services;

import com.mehmethalman.dto.DtoCustomer;

public interface ICustomerService {

     public DtoCustomer findCustomerById(Long id);
}
