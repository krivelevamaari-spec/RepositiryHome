package collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        User user1 = new User("Anja", 30, "ж");
        User user2 = new User("Timur", 36, "м");
        User user3 = new User("Kolja", 21, "м");
        User user4 = new User("Mona", 12, "ж");
        User user5 = new User("Timur", 36, "м");

        List<User> userList = new ArrayList<>();
        userList.add(user1);
        userList.add(user2);
        userList.add(user3);
        userList.add(user4);
        userList.add(user5);

        System.out.println("User List");
        for (User user : userList) {
            System.out.println(user);
        }

        Set<User> userSet = new HashSet<>();
        userSet.add(user1);
        userSet.add(user2);
        userSet.add(user3);
        userSet.add(user4);
        userSet.add(user5);

        System.out.println("User Set");
        for (User user : userSet) {
            System.out.println(user);
        }
    }
}
