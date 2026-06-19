package Class_17;

import java.util.*;

public class program4 {
    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();

        set.add(10);
        set.add(40);
        set.add(30);
        set.add(20);
        set.add(50);
        set.add(40); // duplicate (automatically removed)

        System.out.println("Sorted Set: " + set);

        // Second Highest Element
        Integer secondHighest = set.lower(set.last());

        System.out.println("Second Highest Element: " + secondHighest);
    }
}