package com.mehmethalman.services.impl;

import com.mehmethalman.dto.DtoAddress;
import com.mehmethalman.dto.DtoCustomer;
import com.mehmethalman.entites.Address;
import com.mehmethalman.entites.Customer;
import com.mehmethalman.repository.CustomerRepository;
import com.mehmethalman.services.ICustomerService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.util.BeanUtil;

import java.util.Optional;

@Service
public class CustomerServiceImpl implements ICustomerService  {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public DtoCustomer findCustomerById(Long id) {
        DtoCustomer dtoCustomer = new DtoCustomer();
        DtoAddress dtoAddress = new DtoAddress();

        Optional<Customer> optional = customerRepository.findById(id);
        if (optional.isEmpty()){
            return null;
        }
        Customer customer = optional.get();
        Address address = optional.get().getAddress();

        BeanUtils.copyProperties(customer, dtoCustomer);
        BeanUtils.copyProperties(address, dtoAddress);
        dtoCustomer.setAddress(dtoAddress);

        return dtoCustomer;
    }
}
