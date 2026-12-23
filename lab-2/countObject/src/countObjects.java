class countObjects{
    static int count = 0;
    countObjects(){
        count++;
    }
    public static void main(String[] args){
        System.out.println("before creating any class : "+count);
        countObjects obj1 = new countObjects();
        countObjects obj2 = new countObjects();
        countObjects obj3 = new countObjects();
        System.out.println("total objects found after execution : "+count);
    }
}
