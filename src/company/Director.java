package company;

import java.util.ArrayList;
import java.util.Arrays;

import static java.util.Objects.isNull;

public class Director extends Employee implements InterfaseSearch {

    private Employee[] employees;

    private ArrayList<Employee> employees1;

    public Director(String firstName, String lastName, Integer experience) {
        super(firstName, lastName, experience);
    }

    public void addWorker(Employee employee) {
        if(isNull(employees)) {
            employees = new Employee[1];
            employees[0] = employee;
        }else {
            employees = Arrays.copyOf(employees, employees.length + 1);
            employees[employees.length-1] = employee;
        }
    }

    public void addWorker1(Employee employee) {
        if(employees1.isEmpty()){
            employees1 = new ArrayList<>();
        }
            employees1.add(employee);
    }


    @Override
    public Integer getSalary() {
        if(isNull(employees)) {
            return super.getSalary();
        }else{
            return super.getSalary() * employees.length;
        }
    }
    @Override
    public void setProfession() {
        this.profession = Profession.Director;
    }

    @Override
    public String toString() {
        return "Director{" +
                "employees=" + Arrays.toString(employees) +
                ", profession=" + profession +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", salary=" + getSalary() +
                '}';
    }

    @Override
    public boolean search(Director director, String name) {
        return false;
    }

    @Override
    public void search() {

    }
}
