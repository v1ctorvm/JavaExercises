package domain.validators;

import domain.model.Pet;

public class PetValidator {

    public static void validate(Pet pet) {
        validateName(pet.getNome());

    }

    private static void validateName(String name){

        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Pet name is Invalid");
        }

        String regex = "^[a-zA-Z]{2,}(\\s+[a-zA-Z]{2,})+$";
        if (!name.matches(regex)){
            throw new IllegalArgumentException("Incomplete Name, Digit first name and last name!");
        }
    }

    private static void validateAge(Integer age){
        if (age <= 0 || age > 60){
            throw new IllegalArgumentException("Incorrect Age");
        }
    }

}