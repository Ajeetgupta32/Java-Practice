package JavaPraticleExam;

import java.util.Arrays;
import java.util.List;
public class lambdaExpression {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(35,98,58,65,86,57,75,92);

        numbers.stream()
                .filter(n->n%2==0)
                .forEach(System.out::println);

        numbers.stream()
                .map(n->n*n)
                .forEach(System.out::println);

       int max= numbers.stream()
                .max(Integer::compareTo)
                .get();
        System.out.println("maximum number is "+max);



    }
}
        