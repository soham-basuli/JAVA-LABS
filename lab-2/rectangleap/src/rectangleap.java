import java.util.*;
class rectangle{
    float length;
    float breadth;
    float area;
    float perimeter;
    void read(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter length : ");
        length=sc.nextFloat();
        System.out.println("enter breadth : ");
        breadth=sc.nextFloat();
    }
    void calculate(){
        area = length*breadth;
        perimeter = 2*(length+breadth);
    }
    void display(){
        System.out.println("Area is : "+area+" "+","+"Perimeter : "+perimeter);
    }
    public static void main(String[] args){
        rectangle r = new rectangle();
        r.read();
        r.calculate();
        r.display();
    }
}
