package Class_16;

import java.util.HashSet;
import java.util.Set;

public class program1 {

    public static void main(String[] args) {
        // 1. Creating a Set (using HashSet for fast access)
        Set<String> fruitSet = new HashSet<>();

        System.out.println("--- 1. Set Creation and Adding Elements ---");

        // 2. Adding Elements
        fruitSet.add("Apple");
        fruitSet.add("Banana");
        fruitSet.add("Orange");
        fruitSet.add("Grape");

        System.out.println("Initial Set: " + fruitSet);

        // 3. Demonstrating No Duplicates
        boolean isAdded = fruitSet.add("Apple"); // Try to add a duplicate
        System.out.println("Attempted to add 'Apple'. Added: " + isAdded); // Output: false
        System.out.println("Set after attempted duplicate add: " + fruitSet); // Size remains the same

        // 4. Getting Size
        System.out.println("\n--- 2. Size and Check Operations ---");
        System.out.println("Size of the Set: " + fruitSet.size());

        // 5. Checking for Existence
        System.out.println("Does the Set contain 'Banana'? " + fruitSet.contains("Banana")); // true
        System.out.println("Does the Set contain 'Kiwi'? " + fruitSet.contains("Kiwi"));     // false

        // 6. Removing Elements
        System.out.println("\n--- 3. Removing and Iterating ---");
        fruitSet.remove("Orange");
        System.out.println("Set after removing 'Orange': " + fruitSet);

        // 7. Iterating through the Set (Order is not guaranteed with HashSet)
        System.out.println("Elements using Iterator:");
        for (String s : fruitSet) {
            System.out.println("  -> " + s);
        }

        // 8. Enhanced For Loop (Preferred method for iteration)
        System.out.println("\nElements using Enhanced For Loop:");
        for (String fruit : fruitSet) {
            System.out.println("  * " + fruit);
        }

        // 9. Clearing the Set
        fruitSet.clear();
        System.out.println("\n--- 4. Clear Operation ---");
        System.out.println("Set after clearing: " + fruitSet);
        System.out.println("Is the Set empty? " + true);
    }
}