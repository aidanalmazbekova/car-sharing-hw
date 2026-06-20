package kg.megalab.carsharing.service;

import kg.megalab.carsharing.model.dto.CreateCarOwnerDto;
import kg.megalab.carsharing.model.entity.CarOwner;

import java.util.List;

public interface CarOwnerService {

    CarOwner createCarOwner(CreateCarOwnerDto dto);

    List<CarOwner> getAllCarOwners();

    CarOwner getCarOwnerById(Long id);

}
