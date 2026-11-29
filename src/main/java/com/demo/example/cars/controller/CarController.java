package com.demo.example.cars.controller;

import com.demo.example.cars.model.Car;
import com.demo.example.cars.service.CarService;

import java.util.List;
import java.util.Map;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/")
public class CarController {

    private final CarService carService;

    @GetMapping("/car")
    public List<Car> listCars(@RequestHeader Map<String, String> headers) {
        return carService.listCar();
    }

    @GetMapping("/car/{id}")
    public Car getCars(@RequestHeader Map<String, String> headers, @PathVariable String id) {
        return carService.getCar(id);
    }

    @DeleteMapping("/car/{id}")
    public boolean deleteCars(@RequestHeader Map<String, String> headers, @PathVariable String id) {
        return carService.deleteCar(id);
    }

    @PutMapping("/car/{id}")
    public Car deleteLogicCarById(@PathVariable String id) {
        return carService.deleteLogicCar(id);
    }
}
