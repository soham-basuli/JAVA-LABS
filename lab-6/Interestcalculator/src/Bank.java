class Bank {
    double balance = 50000;
    static class InterestCalculator {

        static void calculateInterest(double p, double r, double t) {


            double si = (p * r * t) / 100;
            System.out.println("Simple Interest is: " + si);
        }
    }
    public static void main(String[] args) {
        Bank.InterestCalculator.calculateInterest(10000, 5, 2);
    }
}
