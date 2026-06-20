package kg.megalab.carsharing.service;

import kg.megalab.carsharing.model.dto.AdDto;
import kg.megalab.carsharing.model.entity.Car;

import java.util.List;

public interface CarService {

    Car createCar(AdDto dto);

    List<Car> getAllCars();

    Car getCarById(Long id);

}
