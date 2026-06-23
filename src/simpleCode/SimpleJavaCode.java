package simpleCode;

public class SimpleJavaCode {

    public void forLoop(){

        System.out.println("ForLoop with increment : ");
        for(int i = 0 ; i <= 10 ; i++){     //increment
            System.out.println("increment for iteration " + i +  " : " + i);
        }
            System.out.println(" ");
        System.out.println("ForLoop with decrement : ");
        for(int j = 20 ; j >= 0 ; j--){     //decrement
            System.out.println("decrement for iteration " + j + " : " + j);
        }
            System.out.println(" ");
    }
    public void whileLoop(){
        System.out.println("WhileLoop with increment : ");

        int age = 0;        //initialization
        while(age <= 20){   //condition
            System.out.println("increment while count " + age + " : " + age);
            age++;          //increment
        }
            System.out.println( " " );

        System.out.println("WhileLoop with decrement : ");
        int rocketLaunch = 20;
        while(rocketLaunch >= 0){
            System.out.println(" decrement while count " + rocketLaunch + " : " + rocketLaunch);
                rocketLaunch--;
        }
            System.out.println(" ");

    }
    public void doWhileLoop(){
        System.out.println("doWhileLoop with increment : ");

        int number = 0;
        do{
            System.out.println("increment doWhile count " + number + " : " + number);
            number++;
        }
        while (number <= 10);

        System.out.println( " " );
            System.out.println("doWhileLoop with decrement : ");
            int j = 50;
                do{
                    System.out.println("decrement doWhile count " + j + " : " + j);
                    j--;
                }
                while(j >= 42);

    }
    public void nestedForLoop(){
            for(int i = 1 ; i <= 10 ; i++){
                System.out.println(" ");
                for(int j = 1 ; j <= 2  ; j++ ){
                    System.out.println
                            ("iteraion of 'i' is = " + i + " & " +"iteraion of 'j' is = " + j + " (i * j) is : " + (i * j));
                }
            }
    }
    public void breakUsing(){
        for (int i = 101 ; i < 111 ; i++){
            System.out.println("i value is : " + i);
                if(i == 105){
                    break;
                }
        }
        System.out.println("break used to stop execution because if condition satisfied");
    }
    public void continueUsing(){
        int i = 201;
        do{
            System.out.println("iteraion : " + i);
            i++;
            if(i == 204){
                continue;
            }
        }while( i < 208);
    }
    public static void main(String[] args) {
        SimpleJavaCode obj = new SimpleJavaCode();

        obj.forLoop();
        obj.whileLoop();
        obj.doWhileLoop();
        obj.nestedForLoop();
        obj.breakUsing();
        obj.continueUsing();
    }
}
