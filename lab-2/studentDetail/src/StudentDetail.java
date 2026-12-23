import java.util.Scanner;
class Student {
    int roll;
    String name;
    float cgpa;
    Student(int r, String n, float c) {
        roll = r;
        name = n;
        cgpa = c;
    }
    void display() {
        System.out.println("Roll No : " + roll);
        System.out.println("Name    : " + name);
        System.out.println("CGPA    : " + cgpa);
    }
}
public class StudentDetail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        Student[] s = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of student " + (i + 1));

            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter CGPA: ");
            float cgpa = sc.nextFloat();

            s[i] = new Student(roll, name, cgpa);
        }
        System.out.println("\n Student Details ");
        for (int i = 0; i < n; i++) {
            s[i].display();
        }
        int min = 0;
        for (int i = 1; i < n; i++) {
            if (s[i].cgpa < s[min].cgpa) {
                min = i;
            }
        }
        System.out.println("lowest CGPA: " + s[min].name);

        sc.close();
    }
}
