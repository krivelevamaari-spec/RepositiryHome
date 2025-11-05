package tproger;

public class stroca {
    public static void main(String[] args) {

        int number = 123;
        int base = 16;

        String numberAsString = Integer.toString(number,base);
        System.out.println(numberAsString);
    }
}
