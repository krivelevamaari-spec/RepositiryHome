package stringa;

import java.util.Locale;
import java.util.Scanner;

public class Analisator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите текст:");

        String input = scanner.nextLine();

        String[] words = input.split(" ");

        int kolich = words.length;

        System.out.println("Количество слов: " + kolich);

        String longWord = "";
        for (String word : words) {
            if (word.length() > longWord.length()) {
                longWord = word;
            }
        }
        System.out.println("Самое длинное слово: " + longWord);

        int[] count = new int[33];
        input = input.toLowerCase();
        for (char ch : input.toCharArray()) {
            if (ch >= 'а' && ch <= 'я') {
                count[ch - 'а']++;
            }
        }
        for (int i = 0; i < count.length; i++) {
            if (count[i] > 0) {
                System.out.println("Повторение букв: " + (char) ('а' + i) + ": " + count[i]);
            }
        }
        StringBuilder obrat = new StringBuilder();
        for(String word : words){
            StringBuilder reversedWord = new StringBuilder(word);
            reversedWord.reverse();
            obrat.append(reversedWord).append(" ");
        }
        System.out.println("Переворот слов: " + obrat);

        if (input.equals(new StringBuilder(input).reverse().toString())) {
            System.out.println("Это палиндром.");
        } else {
            System.out.println("Это не палиндром.");
        }
        scanner.close();
        }
    }
