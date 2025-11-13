package stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Parents> parent = Arrays.asList(
                new Parents("Parent1", 35, Arrays.asList(
                        new Child("Child11", 5, true),
                        new Child("Child12", 4, false)
                )),
                new Parents("Parent2", 40, Arrays.asList(
                        new Child("Child21", 20, false),
                        new Child("Child22", 15, true),
                        new Child("Child23", 10, true)
                )),
                new Parents("Parent3", 50, Arrays.asList(
                        new Child("Child31", 25, true),
                        new Child("Child32", 20, true),
                        new Child("Child33", 15, false),
                        new Child("Child34", 10, false)
                ))
        );


        System.out.println(parent.stream()
                .mapToLong(Parents -> Parents.getChilds().size())
                .sum()
        );


        parent.stream()
                .filter(Parents -> Parents.getChilds().size()>3)
                .forEach(System.out::println);

        parent.stream()
                .flatMap(Parents -> Parents.getChilds().stream())
                .filter(Child -> Child.getName().contains("2"))
                .forEach(System.out::println);

        System.out.println("Мальчишки: ");
        parent.stream()
                .flatMap(Parents -> Parents.getChilds().stream())
                .filter(Child::isMan)
                .forEach(System.out::println);

        System.out.println("Девочки: ");
        parent.stream()
                .flatMap(Parents -> Parents.getChilds().stream())
                .filter(Child -> !Child.isMan())
                .forEach(System.out::println);

        parent.stream()
                .flatMap(Parents -> Parents.getChilds().stream())
                .map(Child -> Child.getName().toUpperCase())
                .forEach(System.out::println);

        Map<String, Integer> keys = parent.stream()
                .collect(Collectors.toMap(Parents::getName, Parents -> Parents.getChilds().size()));
        System.out.println(keys);







        //parent.stream()
                //.filter((Parents -> {return Parents.getAge() < 42;}))
                //.filter(Parents  -> Parents.getChilds().size()>=3)
                //.flatMap(Parents -> Parents.getChilds().stream())
                //.filter(Child -> Child.getAge()<20)
                //.filter(Child -> !Child.isMan())
                //.map(Child::getName)
                //.map(Parents-> Parents.getName())
                //.peek(System.out::println)
                //.map(name -> name.length())
                //.forEach(System.out::println);



    }
}
