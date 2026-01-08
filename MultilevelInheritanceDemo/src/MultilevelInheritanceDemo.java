import java.util.Scanner;


class Plate {
    double length, width;

    Plate(double l, double w) {
        length = l;
        width = w;
        System.out.println("Plate Constructor Called");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
    }
}


class Box extends Plate {
    double height;

    Box(double l, double w, double h) {
        super(l, w);
        height = h;
        System.out.println("Box Constructor Called");
        System.out.println("Height: " + height);
    }
}


class WoodBox extends Box {
    double thickness;

    WoodBox(double l, double w, double h, double t) {
        super(l, w, h);
        thickness = t;
        System.out.println("WoodBox Constructor Called");
        System.out.println("Thickness: " + thickness);
    }
}


public class MultilevelInheritanceDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the dimensions:");
        System.out.print("Length: ");
        double l = sc.nextDouble();

        System.out.print("Width: ");
        double w = sc.nextDouble();

        System.out.print("Height: ");
        double h = sc.nextDouble();

        System.out.print("Thickness: ");
        double t = sc.nextDouble();


        WoodBox wb = new WoodBox(l, w, h, t);

        sc.close();
    }
}

