package kg.megalab.carsharing.controller;

import kg.megalab.carsharing.model.dto.AdDto;
import kg.megalab.carsharing.model.entity.Car;
import kg.megalab.carsharing.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/car")
public class CarController {
  /*  контроллер для запросов связанных с машинами
    реализовать:
        post на создание машины для аренды
        get на получения всех машин
        get на получение машшины по id
         */
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @PostMapping("/create")
    public ResponseEntity<Car> createCar(@RequestBody AdDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(carService.createCar(dto));
    }


}
