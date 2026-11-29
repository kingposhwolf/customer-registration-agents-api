package com.kingposhwolf.com.customerregistrationagentsapi.controllers;

import com.kingposhwolf.com.customerregistrationagentsapi.dtos.output.customer.CustomerDetailDto;
import com.kingposhwolf.com.customerregistrationagentsapi.enums.Role;
import com.kingposhwolf.com.customerregistrationagentsapi.filters.JWTRequestFilter;
import com.kingposhwolf.com.customerregistrationagentsapi.models.Customer;
import com.kingposhwolf.com.customerregistrationagentsapi.models.User;
import com.kingposhwolf.com.customerregistrationagentsapi.services.CustomerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.restdocs.mockmvc.RestDocumentationRequestBuilders.post;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CustomerController.class)
@AutoConfigureMockMvc(addFilters = false)
public class CustomerControllerTest {
    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    CustomerService customerService;

    @MockitoBean
    JWTRequestFilter jwtRequestFilter;

    @Test
    void createDoesNotReturnAgentCredentials() throws  Exception {
        User agent = new User();
        agent.setPassword("ueuyhdj");
        agent.setPhoneNumber("+255692428600");
        agent.setRole(Role.AGENT);

        Customer saved = new Customer();
        saved.setName("Asha");
        saved.setNida("726346384648");
        saved.setRegisteredBy(agent);

        when(customerService.create(any())).thenReturn(saved);
        when(customerService.createAndMapToDetail(any()))
                .thenReturn(new CustomerDetailDto(saved));

        mockMvc.perform(post("/api/v1/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\n" +
                        "  \"name\": \"John Doe\",\n" +
                        "  \"dob\": \"1990-05-15\",\n" +
                        "  \"wardId\": 1,\n" +
                        "  \"nida\": \"1990123456789002\"\n" +
                        "}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.registeredBy").doesNotExist())
                .andExpect(jsonPath("$.customerData.name").value("Asha"));
    }
}
