package org.amanda;

import org.amanda.pt1.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//        System.out.println( "Hello World!" );
//
//        List<String> names = List.of("Alice", "Bob", "Charlie");
//
//        int day = 3;
//        String result = switch (day) {
//            case 1 -> "Monday";
//            case 2 -> "Tuesday";
//            case 3 -> "Wednesday" ;
//            default -> "Unknown";
//        };
//        System.out.println(result);
//        @NotBlank

        Student student = new Student("Amanda");
        System.out.println(student.name());

        int day = 3;
        String dayString = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Invalid day";
        };
        System.out.println(dayString);

        IAnimal elephant = new Elephant();
        IAnimal snake = new Snake();

        AnimalUtils.checkAnimal(elephant);
        AnimalUtils.checkAnimal(snake);

    }
}
