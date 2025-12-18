import java.util.Scanner;
class Rectangle {
    int length;
    int breadth;
    Rectangle() {
        length = 0;
        breadth = 0;
    }
    Rectangle(int l, int b) {
        length = l;
        breadth = b;
    }
    void area() {
        int result = length * breadth;
        System.out.println("Area of Rectangle: " + result);
    }
}
public class RectangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectangle r1 = new Rectangle();
        System.out.println("Using Default Constructor:");
        r1.area();
        System.out.print("\nEnter length: ");
        int l = sc.nextInt();
        System.out.print("Enter breadth: ");
        int b = sc.nextInt();
        Rectangle r2 = new Rectangle(l, b);
        System.out.println("Using Parameterized Constructor:");
        r2.area();

        sc.close();
    }
}