import java.util.Scanner;

public class CharacterPosition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        int position = str.indexOf(ch);

        if (position != -1)
            System.out.println("Position of entered character: " + position);
        else
            System.out.println("Entered character is not present");

        sc.close();
    }
}


