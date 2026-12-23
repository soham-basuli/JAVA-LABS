import java.util.Scanner;
interface salary{
    void earnings();
    void deduction();
    void bonus();
}
abstract class manager implements salary{
    double basic;
    manager(double basic){
        this.basic=basic;
    }
    public void earnings(){
        double da = 0.80*basic;
        double hra = 0.15*basic;
        double earnings=basic+da+hra;
        System.out.println("earnings - "+earnings);
    }
    public void deduction(){
        double pf = 0.12*basic;
        System.out.println("deduction - "+pf);
    }
}
class substaff extends manager{
    substaff(double basic){
        super(basic);
    }
    public void bonus() {
        double bonus = 0.50*basic;
        System.out.println("bonus - "+bonus);
    }
}
public class interfacesalary{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Name : Soham Basuli" );
        System.out.println("Roll no : 2405460");
        System.out.println();
        System.out.println("enter basic salary : ");
        double basic = sc.nextDouble();
        substaff s = new substaff(basic);
        s.earnings();
        s.deduction();
        s.bonus();
    }
}
