package lab7;

class Calculation extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Square: " + (i * i));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Calculation stopped");
                return;
            }
        }
    }
}

class Logging extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {
            System.out.println("Logging task: " + i);
        }
    }
}

public class MultiThreadDemo {

    public static void main(String[] args)
            throws InterruptedException {

        Calculation t1 = new Calculation();
        Logging t2 = new Logging();

        t1.start();
        t2.start();

        Thread.sleep(2500);

        t1.interrupt();

        t1.join();
        t2.join();

        System.out.println("All threads completed");
    }
}