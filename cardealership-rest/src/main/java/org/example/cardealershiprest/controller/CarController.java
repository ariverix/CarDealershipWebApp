package org.example.cardealershiprest.controller;

import org.example.apicontract.dto.CarRequest;
import org.example.apicontract.dto.CarResponse;
import org.example.apicontract.dto.StatusResponse;
import org.example.apicontract.endpoints.CarApi;
import org.example.cardealershiprest.assemblers.CarModelAssembler;
import org.example.cardealershiprest.service.CarService;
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
public class CarController implements CarApi {

    private final CarService carService;
    private final CarModelAssembler carAssembler;
    private final PagedResourcesAssembler<CarResponse> pagedAssembler;

    public CarController(CarService carService, CarModelAssembler carAssembler,
                         PagedResourcesAssembler<CarResponse> pagedAssembler) {
        this.carService = carService;
        this.carAssembler = carAssembler;
        this.pagedAssembler = pagedAssembler;
    }

    @Override
    public PagedModel<EntityModel<CarResponse>> getAllCars(int page, int size) {
        List<CarResponse> all = carService.getAllCars();
        int start = Math.min(page * size, all.size());
        int end = Math.min(start + size, all.size());
        List<CarResponse> pageContent = all.subList(start, end);
        Page<CarResponse> carPage = new PageImpl<>(pageContent, PageRequest.of(page, size), all.size());
        return pagedAssembler.toModel(carPage, carAssembler);
    }

    @Override
    public EntityModel<CarResponse> getCarById(Long id) {
        return carAssembler.toModel(carService.getCarById(id));
    }

    @Override
    public ResponseEntity<EntityModel<CarResponse>> createCar(CarRequest request) {
        var created = carService.createCar(request);
        var entity = carAssembler.toModel(created);
        return ResponseEntity.created(entity.getRequiredLink("self").toUri()).body(entity);
    }

    @Override
    public EntityModel<CarResponse> updateCar(Long id, CarRequest request) {
        return carAssembler.toModel(carService.updateCar(id, request));
    }

    @Override
    public StatusResponse deleteCar(Long id) {
        return carService.deleteCar(id);
    }
}
