package Class_14;
class thread1 extends Thread{
    public void run(){
        System.out.println("Running " + currentThread().getName());
    }
}
class thread2 extends Thread{
    public void run(){
        System.out.println("Running " + currentThread().getName());
    }
}

public class program_1 {
    public static void main(String[] args) {
        thread1 obj = new thread1();
        thread2 obj2 = new thread2();

        obj.start();
        obj2.start();

    }
}
