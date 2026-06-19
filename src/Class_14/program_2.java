package Class_14;

class threads1 implements Runnable {
    @Override
    public void run() {
        System.out.println("Running " + Thread.currentThread().getName());
    }
}
class threads2 implements Runnable {
    @Override
    public void run() {
        System.out.println("Running " + Thread.currentThread().getName());
    }

}

public class program_2 {
    public static void main(String[] args) {
        threads1 obj1 = new threads1();
        threads1 obj2 = new threads1();
        threads1 obj3 = new threads1();

        threads2 object1 = new threads2();
        threads2 object2 = new threads2();
        threads2 object3 = new threads2();

        Thread t1 = new Thread(obj1, "Thread-1");
        Thread t2 = new Thread(obj2, "Thread-2");
        Thread t3 = new Thread(obj3, "Thread-3");

        Thread t4 = new Thread(object1, "Thread-4");
        Thread t5 = new Thread(object2, "Thread-5");
        Thread t6 = new Thread(object3, "Thread-6");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();
    }
}
