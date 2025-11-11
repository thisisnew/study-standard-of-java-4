package chapter13;

public class ThreadEx {
    public static void main(String[] args) {
        var t1 = new ThreadEx_1();

        var r = new ThreadEx_2();
        var t2 = new Thread(r);


        t1.start();
        t2.start();
    }
}

class ThreadEx_1 extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(getName());
        }
    }
}

class ThreadEx_2 implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName());
        }
    }
}
