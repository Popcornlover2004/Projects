// Name: Sierra Hardy
// Assignment: ArrayList practice

import java.util.ArrayList;

public class Asn5 {
    public static void main(String[] args) {
        // first ArrayList holds Strings
        ArrayList<String> foods = new ArrayList<String>();
        foods.add("Pizza");
        foods.add("Tacos");
        foods.add("Sushi");
        foods.add("Pasta");

        // second ArrayList holds Integers
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        // display the foods with a basic for loop
        System.out.println("Foods list:");
        for (int i = 0; i < foods.size(); i++) {
            System.out.println(foods.get(i));
        }

        // display the numbers with an enhanced for loop
        System.out.println("Numbers list:");
        for (Integer n : numbers) {
            System.out.println(n);
        }

        // operation 1: remove the first item from each list
        foods.remove(0);
        numbers.remove(0);

        // operation 2: replace the item at position 1 in each list
        foods.set(1, "Burgers");
        numbers.set(1, 99);

        // display both lists again because the data changed
        System.out.println("Foods list after remove and set:");
        for (int i = 0; i < foods.size(); i++) {
            System.out.println(foods.get(i));
        }

        System.out.println("Numbers list after remove and set:");
        for (Integer n : numbers) {
            System.out.println(n);
        }
    }
}