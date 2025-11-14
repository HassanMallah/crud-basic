package com.hassan.crudoperation4.controller;


import com.hassan.crudoperation4.Service.AnimalService;
import com.hassan.crudoperation4.model.Animal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AnimalsController {




    private final AnimalService animalService;

    public AnimalsController(AnimalService animalService) {
        this.animalService = animalService;
    }


    @PostMapping("/animal")
    public void addAnimal(@RequestBody Animal animal){
        animalService.addAnimal(animal);

    }

    @GetMapping("/animals")
    public List<Animal> getAnimals(){

        return animalService.getAnimals();
    }



}
