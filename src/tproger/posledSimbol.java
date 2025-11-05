package tproger;

public class posledSimbol {
    public static void main(String[] args) {

        String string = "женяженяженяженя";

        if(string.length()>0){
            char Lastcahr = string.charAt(string.length()-1);
            System.out.println("Последний символ " + Lastcahr);
        } else {
            System.out.println("Строка пустая");
        }

    }
}
