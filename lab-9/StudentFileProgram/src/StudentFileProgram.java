import java.io.*;
import java.util.Scanner;

public class StudentFileProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("Enter student details:");
            System.out.print("Roll No: ");
            int rollNo = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Subject: ");
            String subject = sc.nextLine();

            System.out.print("Marks: ");
            double marks = sc.nextDouble();

            sc.nextLine();


            System.out.print("Enter the name of existing file: ");
            String fileName = sc.nextLine();

            FileWriter fw = new FileWriter(fileName, true);
            fw.write("Roll No: " + rollNo + "\n");
            fw.write("Name: " + name + "\n");
            fw.write("Subject: " + subject + "\n");
            fw.write("Marks: " + marks + "\n");
            fw.write("---------------------------\n");
            fw.close();

            // Read from file
            System.out.println("\nDisplaying file contents:\n");
            FileReader fr = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}