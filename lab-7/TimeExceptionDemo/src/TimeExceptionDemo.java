import java.util.Scanner;

class invalidhourexception extends Exception{
    public invalidhourexception(String msg){
        super(msg);
    }
}
class invalidminuteexception extends Exception{
    public invalidminuteexception(String msg){
        super(msg);
    }
}
class invalidsecondexception extends Exception{
    public invalidsecondexception(String msg){
        super(msg);
    }
}
class Time{
    int hour,min,sec;
    void gettime(){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("enter hours : ");
            hour=sc.nextInt();
            if(hour > 24 || hour <0){
                throw new
                        invalidhourexception("hour is not greater than 24.");
            }
            System.out.println("enter minutes : ");
            min=sc.nextInt();
            if(min>60 || min<0){
                throw new
                        invalidminuteexception("min is not greater than 60.");
            }
            System.out.println("enter seconds :");
            sec=sc.nextInt();
            if(sec>60 || sec<0){
                throw new
                        invalidsecondexception("second is not greater ghan 60.");
            }
            System.out.println("correct time : "+hour+";"+min+";"+sec);
        }catch (invalidhourexception e){
            System.out.println("caught : "+e);
        }catch (invalidminuteexception e){
            System.out.println("caught : "+e);
        }catch(invalidsecondexception e){
            System.out.println("caught : "+e);
        }
    }
}
public class TimeExceptionDemo{
    public static void main(String[]args){
        Time ta =new Time();
        ta.gettime();
    }



}