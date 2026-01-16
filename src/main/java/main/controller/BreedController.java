package main.controller;

import main.dto.BreedDTO;
import main.model.Breed;
import main.service.BreedServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/breed")
public class BreedController {

    @Autowired
    BreedServiceImpl breedService;

    @GetMapping("/{id}")
    public ResponseEntity<Breed> getBreedById(@PathVariable("id") Long id) {
        Breed breed = breedService.getById(id);
        return ResponseEntity.status(HttpStatus.OK).body(breed);
    }

    @PostMapping({"/getAllBreeds", "/getAllBreedsUser"})
    public ResponseEntity<List<Breed>> getAllBreeds() {
        List<Breed> breeds = breedService.getAllBreeds();
        return ResponseEntity.status(HttpStatus.OK).body(breeds);
    }

    @PostMapping
    public ResponseEntity<Breed> insertBreed(@RequestBody Breed breed) {
        breedService.insertBreed(breed);
        return ResponseEntity.status(HttpStatus.OK).body(breed);
    }

    @PostMapping("/update")
    public ResponseEntity<Breed> updateBreed(@RequestBody Breed breed) {
        breed.setId(breed.getId());
        breedService.updateBreed(breed);
        return ResponseEntity.status(HttpStatus.OK).body(breed);
    }

    @PostMapping("/delete")
    public ResponseEntity<List<Breed>> deleteBreed(@RequestBody BreedDTO breedDTO){
        breedService.deleteBreedById(breedDTO.getId());
        return getAllBreeds();
    }

    @PostMapping("/searchByBreed")
    public ResponseEntity<List<Breed>> searchBreed(@RequestBody Breed breed){
        List<Breed> breeds = breedService.searchBreedByName(breed.getName());
        return ResponseEntity.status(HttpStatus.OK).body(breeds);
    }

    @PostMapping("searchByDescription")
    public ResponseEntity<List<Breed>> searchByDescription(@RequestBody Breed breed){
        List<Breed> breeds = breedService.searchBreedByDescription(breed.getDescription());
        return ResponseEntity.status(HttpStatus.OK).body(breeds);
    }
}
