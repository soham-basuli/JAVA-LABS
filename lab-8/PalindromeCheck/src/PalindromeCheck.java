import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        String reverse = new StringBuffer(str).reverse().toString();

        if (str.equalsIgnoreCase(reverse))
            System.out.println("Entered string is palindrome");
        else
            System.out.println("Entered string is not a palindrome");

        sc.close();
    }
}
