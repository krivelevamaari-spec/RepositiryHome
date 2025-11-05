package student;

import java.util.Objects;

public class students {
    private String name;
    private double grade;

    public students(String name, double grade) {
        setName(name);
        setGrade(grade);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new EmptyNameException("имя не может быть пустым");
        }
        this.name = name;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        if (grade < 1.0 || grade > 10.0) {
            throw new InvalidGradeException("оценка должна быть в заданном диапазоне");
        }
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "students{" +
                "name='" + name + '\'' +
                ", grade=" + grade +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        students students = (students) o;
        return Double.compare(grade, students.grade) == 0 && Objects.equals(name, students.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, grade);
    }
}
