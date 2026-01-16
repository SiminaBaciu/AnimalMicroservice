package main.repository;

import main.model.Breed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BreedRepository extends JpaRepository<Breed, Long> {
    Breed getByName(String name);

    List<Breed> searchBreedByName(String name);

    @Query("SELECT b.description FROM Breed b WHERE LOWER(b.description) LIKE LOWER(concat('%', :description,'%'))")
    List<Breed> searchBreedByDescription(@Param("description") String description);

    Breed getById(Long id);
}
