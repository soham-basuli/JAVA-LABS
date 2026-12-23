import java.util.Scanner;

public class CompareStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first String: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second String for comparison: ");
        String str2 = sc.nextLine();

        int diff = Math.abs(str1.compareTo(str2));

        System.out.println("The difference between ASCII value is " + diff);

        sc.close();
    }
}
