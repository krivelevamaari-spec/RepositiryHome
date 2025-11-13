package stream.chisla;

import java.util.Arrays;
import java.util.Optional;
import java.util.OptionalInt;

public class massivChisel {
    public static void main(String[] args) {

    int[] massiv = {25, 63, 8, 14, 5, 36, 72, 12};

    OptionalInt max = Arrays.stream(massiv).max();
    System.out.println("Максимальное число: " + max.getAsInt());


    OptionalInt min = Arrays.stream(massiv).min();
    System.out.println("Минимальное число: " + min.getAsInt());

    int sum = Arrays.stream(massiv)
            .filter(i -> i % 2 ==0)
            .sum();
    System.out.println("Сумма четных чисел: " + sum);

    Arrays.stream(massiv, 4, massiv.length)
            .forEach(System.out::println);

    int totalSum = Arrays.stream(massiv).sum();
    System.out.println("Общая сумма :" + totalSum);

    int sumNechet = Arrays.stream(massiv)
            .filter(i -> i % 2 !=0)
            .sum();
    System.out.println("Сумма нечетных чисел: " + sumNechet);

    }
}
