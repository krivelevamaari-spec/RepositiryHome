package student;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class StudentGroup {
    private String groupName;
    private List<students> students;
    private int maxSize;

    public StudentGroup(String groupName, int maxSize) {
        if(maxSize <=0) {
            throw new InvalidGroupSizeException("максимальный размер должен быть положительным, получено " + maxSize);
        }
        if(groupName == null || groupName.isEmpty()){
            throw new EmptyNameException("название должно быть");
        }
        this.groupName = groupName.trim().toUpperCase(Locale.ROOT);
        this.maxSize = maxSize;
        this.students = new ArrayList<>();
    }

    public String getGroupName() {
        return groupName;
    }

    public List<students> getStudents() {
        return students;
    }

    public int getMaxSize() {
        return maxSize;
    }
    public void addStudent(students student){
        if(students.size() >= maxSize){
            throw new RuntimeException("группа заполнена " + maxSize);
        }
        if(student == null){
            throw new IllegalArgumentException("студент не может быть null");
        }
        if(students.contains(student)){
            throw new IllegalArgumentException("студент уже есть в группе");
        }
        students.add(student);
    }

    public void removeStudent(String name){
        if(name == null || name.isEmpty()){
            throw new EmptyNameException("имя не может быть пустым");
        }
    }

}
