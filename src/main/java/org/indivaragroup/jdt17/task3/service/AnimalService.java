package org.indivaragroup.jdt17.task3.service;

import org.indivaragroup.jdt17.task3.model.Animal;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class AnimalService {

    private final Animal animal;

    public AnimalService(@Qualifier("Dog") Animal animal) {
        this.animal = animal;
    }

    public void printSound() {
        System.out.println(animal.sound());
    }

}
