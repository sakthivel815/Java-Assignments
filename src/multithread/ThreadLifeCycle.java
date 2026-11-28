package multithread;

public class ThreadLifeCycle {
    public static void main(String[] args) throws InterruptedException {

        Thread t = new Thread(() -> {
            System.out.println("Order processing started");

            try {
                System.out.println("Thread is going to sleep");
                Thread.sleep(3000);
                System.out.println("Order processing continued");

            } catch (InterruptedException e) {
                System.out.println(e);
            }

        });

        // NEW state
        System.out.println("State: " + t.getState());

        // Start the thread
        t.start();

        // RUNNABLE state
        System.out.println("State: " + t.getState());

        // Wait until the thread enters sleep
        Thread.sleep(100);

        // TIMED_WAITING state
        System.out.println("State: " + t.getState());

        // Wait for thread completion
        t.join();

        // TERMINATED state
        System.out.println("State: " + t.getState());
    }
}

