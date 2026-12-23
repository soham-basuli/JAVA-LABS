import java.util.Scanner;
class box{
    float length;
    float width;
    float height;
    float volume() {
        return length * width * height;
    }
}
class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        box b = new box();
        System.out.print("Enter length: ");
        b.length = sc.nextFloat();
        System.out.print("Enter width: ");
        b.width = sc.nextFloat();
        System.out.print("Enter height: ");
        b.height = sc.nextFloat();
        System.out.println("Volume = "+b.volume());
    }
}
