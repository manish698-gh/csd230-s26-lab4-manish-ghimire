package app.repositories;

import app.entities.FootballEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FootballRepository extends JpaRepository<FootballEntity, Long> {
    // Custom query methods if needed
    List<FootballEntity> findByBrand(String brand);
    List<FootballEntity> findByMaterial(String material);
    List<FootballEntity> findBySize(String size);
}