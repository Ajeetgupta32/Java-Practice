package Pratice5;

import java.util.stream.Stream;

public class SquareEachElement {
    public static void main(String[] args) {
        Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .map(n->n*n)
                .forEach(System.out::println);
    }
}
