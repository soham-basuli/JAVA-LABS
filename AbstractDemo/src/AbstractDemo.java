import java.util.Scanner;
abstract class Student {
    protected String rollNo;
    protected String regNo;
    public void getInput() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter Roll No: ");
        rollNo = scan.nextLine();
        System.out.print("Enter Registration No: ");
        regNo = scan.nextLine();
    }
    public abstract void course();
}
class Kiitian extends Student {
    private String courseName;
    @Override
    public void course() {
        courseName = "B.Tech. (Computer Science & Engg)";
    }
    public void display() {
        System.out.println("\n--- Kiitian Details ---");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Registration No: " + regNo);
        System.out.println("Course: " + courseName);
    }
}
public class AbstractDemo {
    public static void main(String[] args) {
        Kiitian student = new Kiitian();
        student.getInput();
        student.course();
        student.display();
    }
}