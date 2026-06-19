package Class_17;

import java.util.ArrayList;


public class program1 {
    public static void main(String[] args) {

        // Create an ArrayList of Integer type
        ArrayList<Integer> list = new ArrayList<>();

        // Add elements to the list
        list.add(10);
        list.add(20);
        list.add(30);

        // Print the ArrayList
        System.out.println("ArrayList elements: " + list);

        // Access element using index
        System.out.println("First element: " + list.get(0));

        // Update element
        list.set(1, 25);
        System.out.println("After update: " + list);

        // Remove element
        list.remove(2);
        System.out.println("After removal: " + list);

        // Size of ArrayList
        System.out.println("Size of ArrayList: " + list.size());
    }
}