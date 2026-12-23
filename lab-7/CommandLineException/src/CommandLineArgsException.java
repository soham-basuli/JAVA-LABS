class commandLineArgs extends Exception{
    commandLineArgs(String msg){
        super(msg);
    }
}
class CommandLineArgsException{
    public static void main(String[] args){
        try{
            if(args.length>4 || args.length<4){
                throw new commandLineArgs("length more than 4");
            }
            int sum=0;
            for(int i=0;i<4;i++){
                int num=Integer.parseInt(args[i]);
                sum+=num*num;
            }
            System.out.println("sum of squares : "+sum);
        }catch(commandLineArgs e){
            System.out.println("caught exception : "+e);
        }
    }
}