package org.example.cardealershiprest.controller;

import org.example.apicontract.dto.EmployeeRequest;
import org.example.apicontract.dto.EmployeeResponse;
import org.example.apicontract.dto.StatusResponse;
import org.example.apicontract.endpoints.EmployeeApi;
import org.example.cardealershiprest.assemblers.EmployeeModelAssembler;
import org.example.cardealershiprest.service.EmployeeService;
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
public class EmployeeController implements EmployeeApi {

    private final EmployeeService employeeService;
    private final EmployeeModelAssembler employeeAssembler;
    private final PagedResourcesAssembler<EmployeeResponse> pagedAssembler;

    public EmployeeController(EmployeeService employeeService, EmployeeModelAssembler employeeAssembler,
                              PagedResourcesAssembler<EmployeeResponse> pagedAssembler) {
        this.employeeService = employeeService;
        this.employeeAssembler = employeeAssembler;
        this.pagedAssembler = pagedAssembler;
    }

    @Override
    public PagedModel<EntityModel<EmployeeResponse>> getAllEmployees(int page, int size) {
        List<EmployeeResponse> all = employeeService.getAllEmployees();
        int start = Math.min(page * size, all.size());
        int end = Math.min(start + size, all.size());
        List<EmployeeResponse> pageContent = all.subList(start, end);
        Page<EmployeeResponse> employeePage = new PageImpl<>(pageContent, PageRequest.of(page, size), all.size());
        return pagedAssembler.toModel(employeePage, employeeAssembler);
    }

    @Override
    public EntityModel<EmployeeResponse> getEmployeeById(Long id) {
        return employeeAssembler.toModel(employeeService.getEmployeeById(id));
    }

    @Override
    public ResponseEntity<EntityModel<EmployeeResponse>> createEmployee(EmployeeRequest request) {
        var created = employeeService.createEmployee(request);
        var entity = employeeAssembler.toModel(created);
        return ResponseEntity.created(entity.getRequiredLink("self").toUri()).body(entity);
    }

    @Override
    public StatusResponse deleteEmployee(Long id) {
        return employeeService.deleteEmployee(id);
    }
}
