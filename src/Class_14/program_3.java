package Class_14;
class threads3 extends Thread
{
    public void run(){
        for(int i=0;i<=10;i++){
            System.out.println(i);
        }
    }
}
class threads4 extends Thread
{
    public void run(){
        for(int i=0;i<=10;i++){
            System.out.println(i);
        }
    }
}

public class program_3 {
    public static void main(String[] args)
    {
        threads3 t1 = new threads3();
        threads4 t2 = new threads4();

        t1.start();
        t2.start();

    }

}
