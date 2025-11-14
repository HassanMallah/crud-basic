package com.hassan.crudoperation4.repository;


import com.hassan.crudoperation4.model.Animal;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AnimalRepo {


    List<Animal> animals = new ArrayList<>();

    public void add(Animal animal) {

        animals.add(animal);
    }

    public List<Animal> getAnimals() {

        return animals;
    }
}
