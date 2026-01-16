package main.service;

import main.model.Animal;
import main.model.Breed;
import main.repository.BreedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BreedServiceImpl implements BreedService {
    @Autowired
    private BreedRepository breedRepository;
    @Autowired
    private AnimalService animalService;

    public Breed getById(Long id) {
        return breedRepository.getById(id);
    }

    public Breed insertBreed(Breed breed) {
        return breedRepository.save(breed);
    }

    public List<Breed> getAllBreeds() {
        return breedRepository.findAll();
    }

    public Breed updateBreed(Breed breed) {
        return breedRepository.save(breed);
    }

    public void deleteBreedById(Long id){
        List<Animal> animals = animalService.getAnimalsByBreed(id);
        if (animals != null && !animals.isEmpty()) {
            for(int i = 0; i < animals.size(); i++){
                Animal animal = animals.get(i);
                animalService.deleteAnimal(animal.getId());
            }
        }
        breedRepository.deleteById(id);
    }

    @Override
    public Breed getByName(String name) {
        return breedRepository.getByName(name);
    }

    @Override
    public List<Breed> searchBreedByName(String name) {
        return breedRepository.searchBreedByName(name);
    }

    public List<Breed> searchBreedByDescription(String description){
        return breedRepository.searchBreedByDescription(description);
    }
}
