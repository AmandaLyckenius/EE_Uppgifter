package org.amanda;

public class Elephant implements IMammal {

    @Override
    public void giveBirth() {
        System.out.println("Baby elephant is born");
    }

    @Override
    public void makeSound() {
        System.out.println("Elephant sound!");
    }
}
