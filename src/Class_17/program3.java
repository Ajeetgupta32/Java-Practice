package Class_17;

import java.util.*;

public class program3 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);
        list.add(30);
        list.add(300);
        list.add(308);
        list.add(305);
        list.add(209);

        System.out.println("Original ArrayList: " + list);
        Set<Integer> set = new HashSet<>(list);
        ArrayList<Integer> newList = new ArrayList<>(set);

        System.out.println("After Removing Duplicates: " + newList);
    }
}
