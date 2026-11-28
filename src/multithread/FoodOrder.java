package multithread;

class Food {
    boolean isReady = false;

    synchronized void collectFood() {

        while (!isReady) {
            System.out.println("Customer is waiting for food");

            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        System.out.println("Customer received the food");
    }

    synchronized void prepareFood() {

        System.out.println("Chef is preparing food");
        isReady = true;
        System.out.println("Food is ready");

        notify();
    }
}

public class FoodOrder {
    public static void main(String[] args) throws InterruptedException {

        Food food = new Food();

        // Thread 1 - Customer
        Thread customer = new Thread(() -> {
            food.collectFood();
        });
        
        // Thread 2 - Chef
        Thread chef = new Thread(() -> {

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            food.prepareFood();
        });

        customer.start();
        chef.start();
        
        customer.join();
        chef.join();
        
        System.out.println("Order completed");
    }
}

