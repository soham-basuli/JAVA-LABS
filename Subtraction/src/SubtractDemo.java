class Subtraction {
    void subtract(int a, int b) {
        int result = a - b;
        System.out.println("Subtraction of two integers: " + result);
    }
    void subtract(int a, int b, int c) {
        int result = a - b - c;
        System.out.println("Subtraction of three integers: " + result);
    }
    void subtract(double a, double b) {
        double result = a - b;
        System.out.println("Subtraction of two double values: " + result);
    }
}
public class SubtractDemo{
    public static void main(String[] args) {
        Subtraction s = new Subtraction();
        s.subtract(20, 10);
        s.subtract(50, 20, 5);
        s.subtract(25.5, 10.2);
    }
}
