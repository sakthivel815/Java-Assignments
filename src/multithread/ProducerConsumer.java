package multithread;

class Store {
    int productCount = 0;

    synchronized void produceOne() {

        productCount++;
        System.out.println("Producer created a product");
        System.out.println("Available products: " + productCount);

        notify();
    }
    synchronized void produceTwo() {

    	productCount = productCount + 2;
        System.out.println("Producer created 3 products");
        System.out.println("Available products: " + productCount);

        notifyAll();
    }
    synchronized void consume() {

        while (productCount == 0) {
            System.out.println(
                Thread.currentThread().getName()
                + " is waiting for product"
            );
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        productCount--;
        System.out.println(
            Thread.currentThread().getName()
            + " consumed a product"
        );
        System.out.println("Remaining products: " + productCount);
    }
}

public class ProducerConsumer {
    public static void main(String[] args) throws InterruptedException {

    	Store store = new Store();

        Thread t1 = new Thread(() -> {
            store.consume();
        }, "Consumer 1");

        Thread t2 = new Thread(() -> {
            store.consume();
        },"Consumer 2");

        Thread t3 = new Thread(() -> {
            store.consume();
        },"Consumer 3");

        t1.start();
        t2.start();
        t3.start();

        Thread.sleep(1000);

        Thread t4 = new Thread(() -> {

            store.produceOne();

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e);
                return;
            }
            store.produceTwo();
        });
        t4.start();

        t4.join();
        
        t1.join();
        t2.join();
        t3.join();

        System.out.println("All products consumed");
    }
}

