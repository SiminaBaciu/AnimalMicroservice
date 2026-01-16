package main.service;

import main.model.Breed;

import java.util.List;

public interface BreedService {
    public Breed getById(Long id);
    public Breed insertBreed(Breed breed);
    public List<Breed> getAllBreeds();
    public Breed updateBreed(Breed breed);
    public void deleteBreedById(Long id);
    public Breed getByName(String name);
    public List<Breed> searchBreedByName(String name);
    public List<Breed> searchBreedByDescription(String description);
}

