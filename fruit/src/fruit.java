
class Fruit {
    void show() {
        System.out.println("This is a Fruit");
    }
}


class Banana extends Fruit {
    void show() {
        System.out.println("This is a Banana");
    }
}


class Cherry extends Fruit {
    void show() {
        System.out.println("This is a Cherry");
    }
}


public class fruit {
    public static void main(String[] args) {

        // Calling show() of each class
        Fruit f = new Fruit();
        Banana b = new Banana();
        Cherry c = new Cherry();

        System.out.println("Calling show() functions:\n");

        f.show();
        b.show();
        c.show();
    }
}

