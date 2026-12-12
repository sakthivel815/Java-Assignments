package corejava_test;

@FunctionalInterface
interface Greeting {
    void message();
}

public class LambdaExample_12 {
    public static void main(String[] args) {

        Greeting obj =()->{
            System.out.println("Welcome to Java Programming");
        };
        obj.message();
    }
}

