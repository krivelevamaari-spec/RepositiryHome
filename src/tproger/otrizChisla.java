package tproger;

import java.util.Scanner;

public class otrizChisla {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число");
        int number = scanner.nextInt();

        if(number<0){
            System.out.println("отрицательное");
        } else {System.out.println("+");}

        scanner.close();
    }
}


