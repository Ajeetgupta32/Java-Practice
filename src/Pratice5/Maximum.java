package Pratice5;

import java.util.Arrays;
import java.util.List;

public class Maximum {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        int maximum = numbers.stream().max(Integer::compareTo).get();
        System.out.println(maximum);
    }

}
