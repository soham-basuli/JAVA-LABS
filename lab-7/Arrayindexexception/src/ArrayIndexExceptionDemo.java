import java.util.*;
public class ArrayIndexExceptionDemo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
        System.out.println("enter a number  :");
        try{
            for(int i=0;i<5;i++){
                arr[i]=sc.nextInt();

            }
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("exception in thread "+e);
        }
    }
}