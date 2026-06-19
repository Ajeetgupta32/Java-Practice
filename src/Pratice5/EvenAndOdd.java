package Pratice5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//public class EvenAndOdd {
////    public static void main(String[] args) {
////        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
////        List<Integer> even = list.stream()
////                .filter(n->n%2 == 0)
////                .collect(Collectors.toList());
////
////        List<Integer> odd = list.stream()
////                .filter(n->n%2 != 0)
////                .collect(Collectors.toList());
////
////        System.out.println("Even numbers in list: " + even);
////        System.out.println("Odd numbers in list: " + odd);
////
////
////    }
//}



public class EvenAndOdd {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("even:  ");
        numbers.stream().filter(number -> number % 2 == 0).forEach(System.out::println);
        System.out.println("odd:  ");
        numbers.stream().filter(number -> number % 2 != 0).forEach(System.out::println);

    }
}
