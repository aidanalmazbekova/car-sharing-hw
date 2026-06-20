package kg.megalab.carsharing.service.impl;

import kg.megalab.carsharing.model.dto.AdDto;
import kg.megalab.carsharing.model.entity.Car;
import kg.megalab.carsharing.model.entity.CarOwner;
import kg.megalab.carsharing.repo.CarOwnerRepo;
import kg.megalab.carsharing.repo.CarRepo;
import kg.megalab.carsharing.service.CarService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarServiceImpl implements CarService {

    private final CarRepo carRepo;
    private final CarOwnerRepo carOwnerRepo;

    public CarServiceImpl(CarRepo carRepo, CarOwnerRepo carOwnerRepo) {
        this.carRepo = carRepo;
        this.carOwnerRepo = carOwnerRepo;
    }

    @Override
    public Car createCar(AdDto dto) {
        Optional<CarOwner> carOwner = carOwnerRepo.findById(dto.customerId());
        if (carOwner.isEmpty()) {
            throw new RuntimeException("CarOwner not found!");
        }
        CarOwner owner = carOwner.get();
        Car car = new Car(dto.model(), dto.year(), dto.rentPerDayPrice(), owner);
        Car savedCar = carRepo.save(car);
        return savedCar;
    }

    @Override
    public List<Car> getAllCars() {
        return carRepo.findAll();
    }

    @Override
    public Car getCarById(Long id) {
        Optional<Car> car = carRepo.findById(id);
        if (car.isEmpty()) {
            throw new RuntimeException("Car with id: " + id + " wasn't found");
        } else {
            return car.get();
        }
    }
}
