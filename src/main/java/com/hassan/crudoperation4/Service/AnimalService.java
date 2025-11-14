package com.hassan.crudoperation4.Service;


import com.hassan.crudoperation4.model.Animal;
import com.hassan.crudoperation4.repository.AnimalRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService {



    private final AnimalRepo animalRepo;

    public AnimalService(AnimalRepo animalRepo) {
        this.animalRepo = animalRepo;
    }


    public void addAnimal( Animal animal) {
        animalRepo.add(animal);
    }

    public List<Animal> getAnimals() {
        return animalRepo.getAnimals();
    }
}
