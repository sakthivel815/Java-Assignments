package string_builder_buffer;

public class StringBufferBuilder {
    public static void main(String[] args) {

        StringBuffer sb1 = new StringBuffer("Hello");
        sb1.reverse();
        System.out.println("Reversed word: " + sb1);

        StringBuilder sb2 = new StringBuilder("Hello");

        sb2.append(" World");
        System.out.println("Appended word: " + sb2);
    }
}

