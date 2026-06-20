package kg.megalab.carsharing.service.impl;

import kg.megalab.carsharing.model.dto.CreateCarOwnerDto;
import kg.megalab.carsharing.model.entity.CarOwner;
import kg.megalab.carsharing.repo.CarOwnerRepo;
import kg.megalab.carsharing.service.CarOwnerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarOwnerServiceImpl implements CarOwnerService {

    private final CarOwnerRepo carOwnerRepo;

    public CarOwnerServiceImpl(CarOwnerRepo carOwnerRepo) {
        this.carOwnerRepo = carOwnerRepo;
    }

    @Override
    public CarOwner createCarOwner(CreateCarOwnerDto dto) {
        CarOwner carOwner = new CarOwner(dto.name(), dto.mail(), dto.phoneNumber());
        CarOwner savedCarOwner = carOwnerRepo.save(carOwner);
        return savedCarOwner;
    }

    @Override
    public List<CarOwner> getAllCarOwners() {
        return carOwnerRepo.findAll();
    }

    @Override
    public CarOwner getCarOwnerById(Long id) {
        Optional<CarOwner> carOwner = carOwnerRepo.findById(id);
        if (carOwner.isEmpty()) {
            throw new RuntimeException("CarOwner with id: " + id + " wasn't found");
        } else {
            return carOwner.get();
        }
    }
}
