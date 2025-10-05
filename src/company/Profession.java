package company;

public enum Profession {
    Director(3),
    Worker(2);

    private Integer koeficient;

    Profession(Integer koeficient) {
        this.koeficient = koeficient;
    }

    public Integer getKoeficient() {
        return koeficient;
    }
}
