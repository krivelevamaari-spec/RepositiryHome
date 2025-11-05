package tproger;

import java.util.Arrays;

public class massiv {
    public static void main(String[] args) {

        int [] array = {5,2,8,1,3};

        Arrays.sort(array);
        System.out.println("Массив отсортированный по возрастанию");
        for(int num : array){
            System.out.println(num + " ");
        }
    }
}
