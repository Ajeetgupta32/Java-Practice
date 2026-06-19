package Class_14;
class threads5 extends Thread{
    public void run(){
        String string = "Ajeet Gupta";
       for(int i=0;i<5;i++){
           System.out.println(string);
       }

    }
}

class threads6 extends Thread{
    public void run(){
        String string = "Ajeet Gupta";
        for(int i=0;i<=5;i++){
            System.out.println(string);
        }
    }
}

public class program_4 {
    public static void main(String[] args) {

        threads5 t1 = new threads5();
        threads6 t2 = new threads6();

        t1.start();
        t2.start();
    }


}
