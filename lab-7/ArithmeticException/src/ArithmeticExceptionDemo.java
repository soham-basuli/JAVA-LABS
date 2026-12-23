public class ArithmeticExceptionDemo {
    public static void main(String[]args){
        int a=10;
        int b=2;
        try{
            int result=a/b;
            System.out.println("result : "+result);
        }catch(ArithmeticException e){
            System.out.println("arithmetic exception caught by try-catch-finally block .");
        }finally {
            System.out.println("finally block executed");
        }
    }
}