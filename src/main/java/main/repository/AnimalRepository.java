package main.repository;

import main.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {
    Animal getByName(String name);

    List<Animal> findAnimalByStatus(String status);

    List<Animal> findAnimalByAge(int age);

    List<Animal> findAnimalBySize(String size);

    List<Animal> findAnimalByArrivalDate(Date arrivalDate);

    @Query("SELECT a FROM Animal a WHERE a.breed.name = :breed")
    List<Animal> findByBreed(@Param("breed") String breed);

    @Query("SELECT a FROM Animal a WHERE " +
            "(:name IS NULL OR LOWER(a.name) LIKE LOWER(concat('%', :name, '%'))) AND " +
            "(:color IS NULL OR LOWER(a.color) LIKE LOWER(concat('%', :color, '%'))) AND " +
            "(:size IS NULL OR LOWER(a.size) LIKE LOWER(concat('%', :size, '%'))) AND " +
            "(:status IS NULL OR LOWER(a.status) LIKE LOWER(concat('%', :status, '%'))) AND " +
            "(:breedName IS NULL OR LOWER(a.breed.name) LIKE LOWER(concat('%', :breedName, '%')))")
    List<Animal> search(
            @Param("name") String name,
            @Param("color") String color,
            @Param("size") String size,
            @Param("status") String status,
            @Param("breedName") String breedName
    );

    @Query("SELECT a FROM Animal a WHERE a.breed.id = :breedId")
    List<Animal> getAnimalByBreed(Long breedId);

    @Query("Select a FROM Animal a ORDER BY a.breed.name ASC")
    List<Animal> findAll();

    @Query("Select a FROM Animal a ORDER BY a.color ASC")
    List<Animal> sortByColor();

}
