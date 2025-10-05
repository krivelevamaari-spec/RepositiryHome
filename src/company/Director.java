package company;

import java.util.Arrays;

import static java.util.Objects.isNull;

public class Director extends Employee {

    private Employee[] employees;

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
}
