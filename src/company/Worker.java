package company;

public class Worker extends Employee {

    public Worker(String firstName, String lastName, Integer experience) {
        super(firstName, lastName, experience);
    }

    @Override
    public void setProfession() {
        this.profession = Profession.Worker;
    }
}
