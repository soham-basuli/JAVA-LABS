import java.io.*;

public class CompareBinaryFiles {
    public static void main(String[] args) {
        String file1 = "fle1.bin";
        String file2 = "file2.bin";

        try {
            FileInputStream fis1 = new FileInputStream(file1);
            FileInputStream fis2 = new FileInputStream(file2);

            int byte1, byte2;
            int position = 1;
            boolean equal = true;

            while ((byte1 = fis1.read()) != -1 && (byte2 = fis2.read()) != -1) {
                if (byte1 != byte2) {
                    equal = false;
                    System.out.println("Two files are not equal: byte position at which two files differ is " + position);
                    break;
                }
                position++;
            }

            if (equal && fis1.read() == fis2.read()) {
                System.out.println("Two files are equal");
            } else if (equal) {
                System.out.println("Two files are not equal: Files have different lengths");
            }

            fis1.close();
            fis2.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}