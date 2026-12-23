import java.util.Scanner;

class NegativeNumberException extends Exception{
    public NegativeNumberException(String message){
        super(message);
    }
}
public class UserDefinedExceptionDemo{
    static void processinput(int num)throws NegativeNumberException{
        if(num<0){
            throw new
                    NegativeNumberException("Number should be positive");

        }else{
            System.out.println("Double value : "+(num*2));
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number : ");
        int num=sc.nextInt();
        try{
            processinput(num);
        }catch(NegativeNumberException e){
            System.out.println("caught exception.");
            System.out.println("exception occured : "+e);
        }
    }
}