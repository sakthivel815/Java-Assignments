package corejava_test;

public class BreakContinue_4 {
    public static void main(String[] args) {

        System.out.println("Using break:");

        for (int i=1;i<= 5;i++) {	//break:Terminates the entire loop immediately.
            if (i==3) {
                break;
            }
            System.out.println(i);
        }
        System.out.println("Using continue:");

        for (int i=1;i<=5;i++) {
            if (i == 3) {
                continue;	//continue:Skips the current iteration and moves to the next iteration
            }
            System.out.println(i);
        }
    }
}

