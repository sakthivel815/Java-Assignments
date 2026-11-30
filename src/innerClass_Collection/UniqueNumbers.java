package innerClass_Collection;

import java.util.HashSet;

public class UniqueNumbers {
    public static void main(String[] args) {

        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        numbers.add(10);
        numbers.add(20);
        numbers.add(60);
        numbers.add(70);
        numbers.add(30);

        for (int num : numbers) {
            System.out.println(num);
        }
    }
}

