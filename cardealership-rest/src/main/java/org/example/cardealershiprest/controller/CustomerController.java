package org.example.cardealershiprest.controller;

import org.example.apicontract.dto.CustomerRequest;
import org.example.apicontract.dto.CustomerResponse;
import org.example.apicontract.dto.StatusResponse;
import org.example.apicontract.endpoints.CustomerApi;
import org.example.cardealershiprest.assemblers.CustomerModelAssembler;
import org.example.cardealershiprest.service.CustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CustomerController implements CustomerApi {

    private final CustomerService customerService;
    private final CustomerModelAssembler customerAssembler;
    private final PagedResourcesAssembler<CustomerResponse> pagedAssembler;

    public CustomerController(CustomerService customerService, CustomerModelAssembler customerAssembler,
                              PagedResourcesAssembler<CustomerResponse> pagedAssembler) {
        this.customerService = customerService;
        this.customerAssembler = customerAssembler;
        this.pagedAssembler = pagedAssembler;
    }

    @Override
    public PagedModel<EntityModel<CustomerResponse>> getAllCustomers(int page, int size) {
        List<CustomerResponse> all = customerService.getAllCustomers();
        int start = Math.min(page * size, all.size());
        int end = Math.min(start + size, all.size());
        List<CustomerResponse> pageContent = all.subList(start, end);
        Page<CustomerResponse> customerPage = new PageImpl<>(pageContent, PageRequest.of(page, size), all.size());
        return pagedAssembler.toModel(customerPage, customerAssembler);
    }

    @Override
    public EntityModel<CustomerResponse> getCustomerById(Long id) {
        return customerAssembler.toModel(customerService.getCustomerById(id));
    }

    @Override
    public ResponseEntity<EntityModel<CustomerResponse>> createCustomer(CustomerRequest request) {
        var created = customerService.createCustomer(request);
        var entity = customerAssembler.toModel(created);
        return ResponseEntity.created(entity.getRequiredLink("self").toUri()).body(entity);
    }

    @Override
    public StatusResponse deleteCustomer(Long id) {
        return customerService.deleteCustomer(id);
    }
}
