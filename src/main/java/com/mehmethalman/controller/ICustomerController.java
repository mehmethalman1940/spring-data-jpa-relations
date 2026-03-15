package com.mehmethalman.controller;

import com.mehmethalman.dto.DtoCustomer;
import com.mehmethalman.services.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;

public interface ICustomerController {

    public DtoCustomer findCustomerById(Long id);

}
