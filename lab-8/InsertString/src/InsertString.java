import java.util.Scanner;

public class InsertString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first String: ");
        String str1 = sc.nextLine();

        System.out.print("Enter string to be inserted: ");
        String str2 = sc.nextLine();

        String result = str1 + " " + str2;

        System.out.println("The string after insertion is: " + result);

        sc.close();
    }
}
