package corejava_test;

public class CountCharacters_5 {
    public static void main(String[] args) {

        String name = "Java ";

        int count = 0;
        for (char ch:name.toCharArray()) {
            count++;
        }
        System.out.println("Number of characters: " + count);
    }
}

