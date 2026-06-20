package kg.megalab.carsharing.repo;

import kg.megalab.carsharing.model.entity.CarOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarOwnerRepo extends JpaRepository<CarOwner, Long> {

}
