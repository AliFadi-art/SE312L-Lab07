package lab7;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Condition;

public class ProducerConsumerLock {

    static class Buffer {

        int data;
        boolean available = false;

        ReentrantLock lock = new ReentrantLock();
        Condition condition = lock.newCondition();

        void produce(int value) throws InterruptedException {

            lock.lock();

            try {
                while (available) {
                    condition.await();
                }

                data = value;
                available = true;

                System.out.println("Produced: " + data);

                condition.signalAll();

            } finally {
                lock.unlock();
            }
        }

        void consume() throws InterruptedException {

            lock.lock();

            try {
                while (!available) {
                    condition.await();
                }

                System.out.println("Consumed: " + data);

                available = false;

                condition.signalAll();

            } finally {
                lock.unlock();
            }
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        Buffer buffer = new Buffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();
    }
}