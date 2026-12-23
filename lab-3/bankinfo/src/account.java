import java.util.Scanner;

class account {
    int acc_no[];
    float balance[];
    int total_users;
    void input(Scanner scan) {
        System.out.print("enter number of users : ");
        total_users = scan.nextInt();
        acc_no = new int[total_users];
        balance = new float[total_users];
        for (int i = 0; i < total_users; i++) {
            System.out.println("enter user " + (i + 1) + " details : ");
            System.out.print("enter account number : ");
            acc_no[i] = scan.nextInt();
            System.out.print("enter balance amount : ");
            balance[i] = scan.nextFloat();
            System.out.println();
        }
    }

    void disp() {
        for (int i = 0; i < total_users; i++) {
            System.out.println("account number : " + acc_no[i]);
            System.out.println("balance amount : " + balance[i]);
        }
    }
}

class person extends account {
    String name[];
    int aadhar_number[];

    void input(Scanner scan) {
        super.input(scan);

        name = new String[total_users];
        aadhar_number = new int[total_users];

        scan.nextLine();

        for (int i = 0; i < total_users; i++) {
            System.out.print("enter name of user " + (i + 1) + " : ");
            name[i] = scan.nextLine();
            System.out.print("enter aadhar number : ");
            aadhar_number[i] = scan.nextInt();
            scan.nextLine();
            System.out.println();
        }
    }

    void disp() {
        for (int i = 0; i < total_users; i++) {
            System.out.println("user " + (i + 1) + " details : ");
            System.out.println("name           : " + name[i]);
            System.out.println("aadhar number  : " + aadhar_number[i]);
            System.out.println("account number : " + acc_no[i]);
            System.out.println("balance amount : " + balance[i]);
            System.out.println();
        }
    }
}
class test {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        person p = new person();
        p.input(scan);
        p.disp();
    }
}
