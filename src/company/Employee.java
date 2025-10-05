package company;

public abstract class Employee extends Person {

    private Integer experience;
    private Integer basicBid = 1000;
    protected Profession profession;

    public Employee(String firstName, String lastName, Integer experience) {
        super(firstName, lastName);
        this.experience = experience;
        setProfession();
    }
    public Integer getSalary() {
        return basicBid * profession.getKoeficient() * experience;
    }

    public abstract void setProfession();

    @Override
    public String toString() {
        return "Employee{" +
                "lastName=" + lastName +
                ", firstName=" + firstName +
                ", experience=" + experience +
                ", profession=" + profession +
                ", salary=" + getSalary() +
                '}';
    }
}