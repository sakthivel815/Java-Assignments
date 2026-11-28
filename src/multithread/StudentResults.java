package multithread;

class Exam {
    boolean resultPublished = false;
    
    // Student 1, 2, 3
    synchronized void student() {

        System.out.println(
            Thread.currentThread().getName()
            + " is waiting for results"
        );
        while (!resultPublished) {

            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        System.out.println(
            Thread.currentThread().getName()
            + " received the result"
        );
    }

    synchronized void teacher() {

        System.out.println("Teacher is publishing results");
        resultPublished = true;
        System.out.println("Results published");

        notifyAll();
    }
}

public class StudentResults {
    public static void main(String[] args) throws InterruptedException {

    	 Exam exam = new Exam();

         // Student threads
         Thread t1 = new Thread(() -> {
             exam.student();
         }, "Student 1");

         Thread t2 = new Thread(() -> {
             exam.student();
         }, "Student 2");

         Thread t3 = new Thread(() -> {
             exam.student();
         }, "Student 3");

         // Teacher thread
         Thread t4 = new Thread(() -> {
             exam.teacher();
         }, "Teacher");

         t1.start();
         t2.start();
         t3.start();

         // Allow students to enter wait()
         Thread.sleep(1000);

         t4.start();

         t1.join();
         t2.join();
         t3.join();
         t4.join();

         System.out.println("All results completed");
    }
}

