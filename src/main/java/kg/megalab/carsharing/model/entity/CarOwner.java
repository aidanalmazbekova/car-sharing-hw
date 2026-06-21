package kg.megalab.carsharing.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "car_owner")
@Getter
@Setter
@NoArgsConstructor
public class CarOwner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String mail;
    private String phoneNumber;
    @OneToMany(mappedBy = "carOwner")
    @JsonIgnore
    private List<Car> cars;

    public CarOwner(String name, String mail, String phoneNumber) {
        this.name = name;
        this.mail = mail;
        this.phoneNumber = phoneNumber;
    }

    public CarOwner(Long id, String name, String mail, String phoneNumber, List<Car> cars) {
        this.id = id;
        this.name = name;
        this.mail = mail;
        this.phoneNumber = phoneNumber;
        this.cars = cars;
    }
}
