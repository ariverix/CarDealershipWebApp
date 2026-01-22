package org.example.cardealershiprest.controller;

import org.example.apicontract.dto.SaleRequest;
import org.example.apicontract.dto.SaleResponse;
import org.example.apicontract.dto.StatusResponse;
import org.example.apicontract.endpoints.SaleApi;
import org.example.cardealershiprest.assemblers.SaleModelAssembler;
import org.example.cardealershiprest.service.SaleService;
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
public class SaleController implements SaleApi {

    private final SaleService saleService;
    private final SaleModelAssembler saleAssembler;
    private final PagedResourcesAssembler<SaleResponse> pagedAssembler;

    public SaleController(SaleService saleService, SaleModelAssembler saleAssembler,
                          PagedResourcesAssembler<SaleResponse> pagedAssembler) {
        this.saleService = saleService;
        this.saleAssembler = saleAssembler;
        this.pagedAssembler = pagedAssembler;
    }

    @Override
    public PagedModel<EntityModel<SaleResponse>> getAllSales(int page, int size) {
        List<SaleResponse> all = saleService.getAllSales();
        int start = Math.min(page * size, all.size());
        int end = Math.min(start + size, all.size());
        List<SaleResponse> pageContent = all.subList(start, end);
        Page<SaleResponse> salePage = new PageImpl<>(pageContent, PageRequest.of(page, size), all.size());
        return pagedAssembler.toModel(salePage, saleAssembler);
    }

    @Override
    public EntityModel<SaleResponse> getSaleById(Long id) {
        return saleAssembler.toModel(saleService.getSaleById(id));
    }

    @Override
    public ResponseEntity<EntityModel<SaleResponse>> createSale(SaleRequest request) {
        var created = saleService.createSale(request);
        var entity = saleAssembler.toModel(created);
        return ResponseEntity.created(entity.getRequiredLink("self").toUri()).body(entity);
    }

    @Override
    public StatusResponse deleteSale(Long id) {
        return saleService.deleteSale(id);
    }
}
