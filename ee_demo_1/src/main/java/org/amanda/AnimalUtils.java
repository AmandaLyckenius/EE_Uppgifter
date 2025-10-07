package org.amanda;

public class AnimalUtils {

    public static void checkAnimal(IAnimal animal) {
        if (animal instanceof IMammal){
            System.out.println("This is a mammal");
        }
        if (animal instanceof IReptile){
            System.out.println("This is a reptile");
        }
    }
}
