// Name: Sierra Hardy
// Assignment: Pet class, second iteration

import java.util.Scanner;

public class Runner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Pet pet1 = new Pet();
        System.out.println(pet1.toString());

        Pet pet2 = new Pet("Buster", "Dog", 11);
        System.out.println(pet2.toString());

        System.out.println("Enter animal type:");
        String type = input.nextLine();
        System.out.println("Enter animal name:");
        String name = input.nextLine();
        System.out.println("Enter animal age:");
        int age = input.nextInt();

        Pet pet3 = new Pet(name, type, age);
        System.out.println(pet3.toString());
    }
}