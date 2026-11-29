package com.kingposhwolf.com.customerregistrationagentsapi.dtos.output.customer;

import com.kingposhwolf.com.customerregistrationagentsapi.models.Customer;
import com.kingposhwolf.com.customerregistrationagentsapi.services.CustomerService;
import lombok.Getter;

@Getter
public class CustomerDetailDto {
    private final CustomerListDto customerData;
    private final  String agentUsername;
    private final Long agentId;

    public CustomerDetailDto(Customer customer){
        this.agentUsername = customer.getRegisteredBy().getUsername();
        this.agentId = customer.getRegisteredBy().getId();
        this.customerData = CustomerService.mapToCustomerListDto(customer);
    }
}
