import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Marks: ");
        int mark = sc.nextInt();

        if (mark >= 90) {
            System.out.println("Grade: O");
        } else if (mark >= 80) {
            System.out.println("Grade: E");
        } else if (mark >= 70) {
            System.out.println("Grade: A");
        } else if (mark >= 60) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: C");
        }

        sc.close();
    }
}
