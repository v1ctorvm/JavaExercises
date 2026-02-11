package domain.model;

import domain.enums.PetSex;
import domain.enums.PetType;

public class Pet {
    String nome;
    PetType petType;
    PetSex petSex;
    PetAddress petAddress;
    int age;
    double weight;
    String breed;

    public Pet() {
    }

    public Pet(String nome, PetType petType, PetSex petSex, PetAddress petAddress, int age, double weight, String breed) {
        this.nome = nome;
        this.petType = petType;
        this.petSex = petSex;
        this.petAddress = petAddress;
        this.age = age;
        this.weight = weight;
        this.breed = breed;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
