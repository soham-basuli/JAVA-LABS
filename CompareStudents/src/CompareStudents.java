import java.util.Scanner;
class Students {
    private String rollNo;
    private String regNo;

    public Students(String rollNo, String regNo) {
        this.rollNo = rollNo;
        this.regNo = regNo;
    }
    public String getRollNo() {
        return rollNo;
    }

    public String getRegNo() {
        return regNo;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Student other = (Student) obj;
        return rollNo.equals(other.rollNo) && regNo.equals(other.regNo);
    }
}
public class CompareStudents {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter details of first student:");
        System.out.print("Roll No: ");
        String roll1 = scan.nextLine();
        System.out.print("Registration No: ");
        String reg1 = scan.nextLine();
        System.out.println("\nEnter details of second student:");
        System.out.print("Roll No: ");
        String roll2 = scan.nextLine();
        System.out.print("Registration No: ");
        String reg2 = scan.nextLine();
        Student s1 = new Student(roll1, reg1);
        Student s2 = new Student(roll2, reg2);
        if (s1.equals(s2)) {
            System.out.println("\nBoth students are equal.");
        } else {
            System.out.println("\nStudents are not equal.");
        }

        scan.close();
    }
}