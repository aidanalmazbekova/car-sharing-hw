package kg.megalab.carsharing.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String model;
    private Integer year;
    private double rentPerDayPrice;
    @ManyToOne
    @JoinColumn(name = "car_owner_id")
    private CarOwner carOwner;

    public Car(String model, Integer year, double rentPerDayPrice, CarOwner carOwner) {
        this.model = model;
        this.year = year;
        this.rentPerDayPrice = rentPerDayPrice;
        this.carOwner = carOwner;
    }

    public Car(Long id, String model, Integer year, double rentPerDayPrice, CarOwner carOwner) {
        this.id = id;
        this.model = model;
        this.year = year;
        this.rentPerDayPrice = rentPerDayPrice;
        this.carOwner = carOwner;
    }
}
