package app.repositories;

import app.entities.MagazineEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MagazineRepository extends JpaRepository<MagazineEntity, Long> {
    // Custom query methods if needed
    List<MagazineEntity> findByTitle(String title);
}