package kg.megalab.carsharing.controller;

import kg.megalab.carsharing.model.dto.AdDto;
import kg.megalab.carsharing.model.entity.Car;
import kg.megalab.carsharing.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/car")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping("/create")
    public ResponseEntity<Car> createCar(@RequestBody AdDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(carService.createCar(dto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Car>> getAllCars() {
        return ResponseEntity.ok(carService.getAllCars());
    }

    @GetMapping("/one-car/{id}")
    public ResponseEntity<Car> getCarById(@PathVariable Long id) {
        return ResponseEntity.ok(carService.getCarById(id));
    }

}
