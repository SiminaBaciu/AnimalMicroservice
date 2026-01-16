package main.service;

import main.dto.AnimalDTO;
import main.model.Animal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface AnimalService {

    public Animal insertAnimal(Animal animal);
    public Animal getAnimalById(Long id);
    public Animal getByName(String name);
    public List<Animal> getAllAnimals();
    public void deleteAnimal(Long id);
    public Animal updateAnimal(Animal animal);
    public List<Animal> findAnimalByStatus(String status);
    public List<Animal> findAnimalByAge(int age);
    public List<Animal> findAnimalBySize(String size);
    public List<Animal> findAnimalByArrivalDate(Date arrivalDate);
    public List<Animal> filterAnimals(int age, String size, String status, Date arrivalDate, String breedName);
    public List<Animal> searchAnimal(AnimalDTO animalDTO);
    public void deleteAll(List<Animal> animals);
    public List<Animal> getAnimalsByBreed(Long breedId);
    public List<Animal> sortByColor();
    Page<Animal> getAllAnimals(Pageable pageable);
}
