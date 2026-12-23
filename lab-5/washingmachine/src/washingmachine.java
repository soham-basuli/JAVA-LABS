interface motor {
    int capacity = 7;

    void run();

    void consume();
}
class washingmachine implements motor {
    public void run() {
        System.out.println("motor worked");
    }

    public void consume() {
        System.out.println("motor consumed");
    }
}
class testmotor{
    public static void main(String[] args){
        motor m = new washingmachine();
        System.out.println("Name : Soham Basuli ");
        System.out.println("Roll no : 2405460 ");
        System.out.println();

        System.out.println("capacity of motor is : "+m.capacity);
    }
}
