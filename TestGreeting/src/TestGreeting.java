interface Greeting {
    void sayHello();
}
class TestGreeting {
    public static void main(String[] args) {
        Greeting g = new Greeting() {
            public void sayHello() {
                System.out.println("Hello! Hope you are having a great day 😊");
            }
        };
        g.sayHello();
    }
}
