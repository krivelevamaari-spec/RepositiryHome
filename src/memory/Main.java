package memory;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        DataService dataService = new LocalMemoryDataService();

        while (true){
            String next = scanner.next();
            if("exit".equals(next)){
                break;
            }else if("get".equals(next)){
                try{
                    System.out.println(dataService.get());
                }catch (NoSuchElementExeption e){
                    System.out.println("no element");
                }
            }else {
                try {
                    dataService.add(next);
                }catch (LowMemoryExeption e){
                    System.out.println("memory is full");
                }
            }
        }
    }
}
