package main.controller;

import main.dto.AnimalDTO;
import main.model.Animal;
import main.model.Breed;
import main.service.AnimalService;
import main.service.BreedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;


@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/animal")
public class AnimalController {

    @Autowired
    AnimalService animalService;

    @Autowired
    BreedService breedService;

    @Autowired
    private main.messaging.AnimalEventPublisher publisher;


    private AnimalDTO getAnimalDTOFromAnimal(Animal animal) {
        AnimalDTO animalDTO = new AnimalDTO();
        animalDTO.setId(animal.getId());
        animalDTO.setAge(animal.getAge());
        animalDTO.setArrivalDate(animal.getArrivalDate());
        animalDTO.setColor(animal.getColor());
        animalDTO.setName(animal.getName());
        animalDTO.setStatus(animal.getStatus());
        animalDTO.setSize(animal.getSize());
        animalDTO.setBreedName(animal.getBreed().getName());
        animalDTO.setPrimaryCode(animal.getPrimaryCode());
        if (animal.getSecondaryCode() != null) {
            animalDTO.setSecondaryCode(animal.getSecondaryCode());
        }

        LocalDate arrivalDate = animal.getArrivalDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate currentDate = LocalDate.now();

        Period period = Period.between(arrivalDate, currentDate);
        long monthsInShelter = period.getYears() * 12L + period.getMonths();
        animalDTO.setMonthsInShelter(monthsInShelter);

        return animalDTO;
    }

    @PostMapping("/{id}")
    private ResponseEntity<AnimalDTO> getAnimalById(@PathVariable("id") Long id) {
        Animal animal = animalService.getAnimalById(id);
        AnimalDTO animalDTO = getAnimalDTOFromAnimal(animal);
        return ResponseEntity.status(HttpStatus.OK).body(animalDTO);
    }

    @CrossOrigin(origins = "http://localhost:4200")
    @PostMapping({"/getAllAnimals", "/getAllAnimalsUser"})
    private ResponseEntity<List<AnimalDTO>> getAllAnimals() {
        List<Animal> animals = animalService.getAllAnimals();
        List<AnimalDTO> animalDTOs = animals.stream().map(this::getAnimalDTOFromAnimal).collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(animalDTOs);
    }

    @PostMapping
    private ResponseEntity<AnimalDTO> insertAnimal(@RequestBody AnimalDTO animalDTO) {
        Animal animal = new Animal();
        animal.setArrivalDate(animalDTO.getArrivalDate());
        animal.setAge(animalDTO.getAge());
        animal.setColor(animalDTO.getColor());
        animal.setName(animalDTO.getName());
        animal.setSize(animalDTO.getSize());
        animal.setStatus(animalDTO.getStatus());
        animal.setBreed(breedService.getByName(animalDTO.getBreedName()));
        animal.setPrimaryCode(animalDTO.getPrimaryCode());
        if (animalDTO.getSecondaryCode() != null) {
            animal.setSecondaryCode(animalDTO.getSecondaryCode());
        }
        animal = animalService.insertAnimal(animal);
        animalDTO = getAnimalDTOFromAnimal(animal);
        publisher.publish("ANIMAL_CREATED", animal.getId(), animal.getName());

        return ResponseEntity.status(HttpStatus.CREATED).body(animalDTO);
    }

    @PostMapping("/update")
    private ResponseEntity<AnimalDTO> updateAnimal(@RequestBody AnimalDTO animalDTO) {
        Animal animal = new Animal();
        animal.setId(animalDTO.getId());
        animal.setAge(animalDTO.getAge());
        animal.setColor(animalDTO.getColor());
        animal.setName(animalDTO.getName());
        animal.setSize(animalDTO.getSize());
        animal.setStatus(animalDTO.getStatus());
        animal.setArrivalDate(animalDTO.getArrivalDate());
        animal.setBreed(breedService.getByName(animalDTO.getBreedName()));
        animal.setPrimaryCode(animalDTO.getPrimaryCode());
        if (animalDTO.getSecondaryCode() != null) {
            animal.setSecondaryCode(animalDTO.getSecondaryCode());
        }
        animal = animalService.updateAnimal(animal);
        animalDTO = getAnimalDTOFromAnimal(animal);
        System.out.println("Updated");
        publisher.publish("ANIMAL_UPDATED", animal.getId(), animal.getName());


        return ResponseEntity.status(HttpStatus.OK).body(animalDTO);
    }

    @PostMapping("/delete")
    private ResponseEntity<List<AnimalDTO>> deleteAnimal(@RequestBody AnimalDTO animalDTO) {
        animalService.deleteAnimal(animalDTO.getId());
        publisher.publish("ANIMAL_DELETED", animalDTO.getId(), null);

        return getAllAnimals();
    }

    @GetMapping("/status/{status}")
    private ResponseEntity<List<AnimalDTO>> getAnimalByStatus(@PathVariable String status) {
        List<Animal> animals = animalService.findAnimalByStatus(status);
        List<AnimalDTO> animalDTOs = animals.stream().map(this::getAnimalDTOFromAnimal).collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(animalDTOs);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<AnimalDTO>> filterAnimals(
            @RequestParam(required = false, defaultValue = "0") int age,
            @RequestParam(required = false) String size,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Date arrivalDate,
            @RequestParam(required = false) String breedName) {

        List<Animal> animals = animalService.filterAnimals(age, size, status, arrivalDate, breedName);
        List<AnimalDTO> animalDTOs = animals.stream()
                .map(this::getAnimalDTOFromAnimal)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(animalDTOs);
    }

    @PostMapping("/search")
    public ResponseEntity<List<AnimalDTO>> searchAnimals(@RequestBody AnimalDTO searchDTO) {
        List<Animal> animals = animalService.searchAnimal(searchDTO);
        List<AnimalDTO> animalDTOS = animals.stream()
                .map(this::getAnimalDTOFromAnimal)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(animalDTOS);
    }

    @PostMapping("/sortByColor")
    public ResponseEntity<List<AnimalDTO>> sortByColor() {
        List<Animal> animals = animalService.sortByColor();
        List<AnimalDTO> animalDTOS = animals.stream()
                .map(this::getAnimalDTOFromAnimal)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(animalDTOS);
    }

    @PostMapping("/getOldestAnimal")
    public ResponseEntity<AnimalDTO> getOldestInShelter() {
        List<Animal> animals = animalService.getAllAnimals();

        AnimalDTO oldestAnimalDTO = animals.stream()
                .map(this::getAnimalDTOFromAnimal)
                .filter(animalDTO -> animalDTO.getStatus().equals("pending"))
                .max(Comparator.comparing(AnimalDTO::getMonthsInShelter))
                .orElse(null);

        if (oldestAnimalDTO == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(oldestAnimalDTO);
    }

    @GetMapping("/getAllAnimalsPage")
    public ResponseEntity<?> getAllAnimalsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "4") int size,
            @RequestParam(defaultValue = "breedName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        try {
            Sort sort = "asc".equalsIgnoreCase(direction) ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

            Pageable pageable = PageRequest.of(page, size, sort);
            Page<Animal> animalsPage = animalService.getAllAnimals(pageable);

            Page<AnimalDTO> animalDTOs = animalsPage.map(this::getAnimalDTOFromAnimal);
            return ResponseEntity.status(HttpStatus.OK).body(animalDTOs);

        } catch(Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.singletonMap("message", e.getMessage()));
        }
    }

    @PostMapping("/checkBreed")
    public ResponseEntity<?> checkBreed(@RequestBody AnimalDTO animalDTO) {
        Breed breed = breedService.getByName(animalDTO.getBreedName());
        if (breed == null) {
            return ResponseEntity.badRequest().body(Collections.singletonMap("message", "Breed does not exist"));
        }
        return ResponseEntity.ok().body(Collections.singletonMap("available", true));
    }

}

