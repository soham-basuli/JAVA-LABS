import java.util.Scanner;


class TwoD {
    double length, breadth;

    TwoD(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double area() {
        return length * breadth;
    }

    double costOfSheet() {
        return area() * 40; // Rs 40 per square ft
    }
}

class ThreeD extends TwoD {
    double height;

    ThreeD(double length, double breadth, double height) {
        super(length, breadth);
        this.height = height;
    }

    double volume() {
        return length * breadth * height;
    }

    double costOfBox() {
        return volume() * 60; // Rs 60 per cubic ft
    }
}


public class PlasticCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter dimensions for 2D Sheet:");
        System.out.print("Length: ");
        double l = sc.nextDouble();
        System.out.print("Breadth: ");
        double b = sc.nextDouble();

        TwoD sheet = new TwoD(l, b);
        System.out.println("Cost of Plastic Sheet: Rs " + sheet.costOfSheet());

        System.out.println("\nEnter dimensions for 3D Box:");
        System.out.print("Length: ");
        double l3 = sc.nextDouble();
        System.out.print("Breadth: ");
        double b3 = sc.nextDouble();
        System.out.print("Height: ");
        double h = sc.nextDouble();

        ThreeD box = new ThreeD(l3, b3, h);
        System.out.println("Cost of Plastic Box: Rs " + box.costOfBox());

        sc.close();
    }
}

