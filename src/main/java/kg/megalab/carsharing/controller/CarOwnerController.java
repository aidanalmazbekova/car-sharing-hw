package kg.megalab.carsharing.controller;

import kg.megalab.carsharing.model.dto.CreateCarOwnerDto;
import kg.megalab.carsharing.model.entity.CarOwner;
import kg.megalab.carsharing.service.CarOwnerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/car-owner")
public class CarOwnerController {

    private final CarOwnerService carOwnerService;

    public CarOwnerController(CarOwnerService carOwnerService) {
        this.carOwnerService = carOwnerService;
    }

    @PostMapping("/create")
    public ResponseEntity<CarOwner> createCarOwner(@RequestBody CreateCarOwnerDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(carOwnerService.createCarOwner(dto));
    }

    @GetMapping("/all")
    public ResponseEntity<List<CarOwner>> getAllCarOwners() {
        return ResponseEntity.ok(carOwnerService.getAllCarOwners());
    }

    @GetMapping("/one-owner/{id}")
    public ResponseEntity<CarOwner> getCarOwnerById(@PathVariable Long id) {
        return ResponseEntity.ok(carOwnerService.getCarOwnerById(id));
    }

}
