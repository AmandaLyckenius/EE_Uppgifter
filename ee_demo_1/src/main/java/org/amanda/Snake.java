package org.amanda;

public class Snake implements IReptile{
    @Override
    public void layEggs() {
        System.out.println("Baby snake!");
    }

    @Override
    public void makeSound() {
        System.out.println("ssss");
    }
}
