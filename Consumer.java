
class Consumer {

    int consumerNo;
    double units;

    static double rate = 5.50;

    Consumer(int consumerNo, double units) {
        this.consumerNo = consumerNo;
        this.units = units;
    }

    static double calculateBill(double units) {
        return units * rate;
    }

    void display() {
        System.out.println("Consumer No: " + consumerNo);
        System.out.println("Units: " + units);
        System.out.println("Bill Amount: " + calculateBill(units));
    }

    public static void main(String[] args) {

        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);

        System.out.println("Before Rate Change:");
        c1.display();
        c2.display();

        rate = 7.0;

        System.out.println("After Rate Change:");
        c1.display();
        c2.display();
    }
}

