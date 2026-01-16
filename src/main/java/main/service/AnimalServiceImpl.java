package main.service;

import main.dto.AnimalDTO;
import main.model.*;
import main.repository.AnimalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnimalServiceImpl implements AnimalService {

    @Autowired
    private AnimalRepository animalRepository;
    @Autowired
    private BreedService breedService;


    public Animal insertAnimal(Animal animal) {
        return animalRepository.save(animal);
    }

    public Animal getAnimalById(Long id) {
        return animalRepository.getById(id);
    }

    public List<Animal> getAllAnimals() {
        return animalRepository.findAll();
    }

    public void deleteAnimal(Long id) {

        animalRepository.deleteById(id);
    }


    public Animal updateAnimal(Animal animal) {
        return animalRepository.save(animal);
    }

    public List<Animal> findAnimalByStatus(String status) {
        List<Animal> animals = animalRepository.findAnimalByStatus(status);
        return animals;
    }

    public List<Animal> findAnimalByAge(int age) {
        List<Animal> animals = animalRepository.findAnimalByAge(age);
        return animals;
    }

    public List<Animal> findAnimalBySize(String size) {
        List<Animal> animals = animalRepository.findAnimalBySize(size);

        return animals;
    }


    public List<Animal> findAnimalByArrivalDate(Date arrivalDate) {
        List<Animal> animals = animalRepository.findAnimalByArrivalDate(arrivalDate);
        return animals;
    }

    public List<Animal> filterAnimals(int age, String size, String status, Date arrivalDate, String breedName) {
        List<Animal> animals = animalRepository.findAll();

        if (age != 0) {
            animals = animals.stream()
                    .filter(a -> a.getAge() == age)
                    .collect(Collectors.toList());
        }

        if (size != null) {
            animals = animals.stream()
                    .filter(a -> a.getSize().equals(size))
                    .collect(Collectors.toList());
        }

        if (status != null) {
            animals = animals.stream()
                    .filter(a -> a.getStatus().equals(status))
                    .collect(Collectors.toList());
        }

        if (arrivalDate != null) {
            animals = animals.stream()
                    .filter(a -> a.getArrivalDate().equals(arrivalDate))
                    .collect(Collectors.toList());
        }

        if (breedName != null) {
            List<Animal> animalsByBreed = animalRepository.findByBreed(breedName);
            animals = animals.stream()
                    .filter(a -> animalsByBreed.contains(a))
                    .collect(Collectors.toList());
        }

        return animals;
    }

    public List<Animal> searchAnimal(AnimalDTO searchDTO) {
        String name = searchDTO.getName() != null ? searchDTO.getName().toLowerCase() : null;
        String color = searchDTO.getColor() != null ? searchDTO.getColor().toLowerCase() : null;
        String size = searchDTO.getSize() != null ? searchDTO.getSize().toLowerCase() : null;
        String status = searchDTO.getStatus() != null ? searchDTO.getStatus().toLowerCase() : null;
        String breedName = null;
        if (searchDTO.getBreedName() != null) {
            Breed breed = breedService.getByName(searchDTO.getBreedName());
            if (breed != null) {
                breedName = breed.getName().toLowerCase();
            }
        }

        return animalRepository.search(name, color, size, status, breedName);
    }

    public Animal getByName(String name) {
        return animalRepository.getByName(name);
    }

    public void deleteAll(List<Animal> animals) {
        animalRepository.deleteAll(animals);
    }

    public List<Animal> getAnimalsByBreed(Long breedId) {
        return animalRepository.getAnimalByBreed(breedId);
    }

    public List<Animal> sortByColor() {
        return animalRepository.sortByColor();
    }

    public Page<Animal> getAllAnimals(Pageable pageable) {
        return animalRepository.findAll(pageable);
    }
}

