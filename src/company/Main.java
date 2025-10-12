package company;

public class Main {
    public static void main(String[] args) {
        Employee w1 = new Worker("W1", "L1", 2 );
        Employee w2 = new Worker("W2", "L2", 3 );
        Employee w3 = new Worker("W3", "L3", 1 );
        Employee w4 = new Worker("W4", "L4", 4 );

        Employee d1 = new Director("D1", "DL1",3);
        Employee d2 = new Director("D2", "DL2",2);

        ((Director)d1).addWorker(w1);
        ((Director)d1).addWorker(w2);
        ((Director)d1).addWorker(w3);

        ((Director)d2).addWorker(d1);

        System.out.println(d1);




    }
}

