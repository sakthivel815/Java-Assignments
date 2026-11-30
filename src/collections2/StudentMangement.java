package collections2;

import java.util.*;

public class StudentMangement{

    public static void main(String[] args) {

        // 1. ArrayList - Student names
        System.out.println("1. ARRAYLIST");

        ArrayList<String> students = new ArrayList<>();

        students.add("Arun");
        students.add("Bala");
        students.add("Kumar");
        students.add("Ravi");

        System.out.println("Students: " + students);


        // 2. Deque - Exam registration
        System.out.println("\n2. DEQUE");

        Deque<String> registration = new ArrayDeque<>();

        registration.addFirst("Arun");
        registration.addLast("Bala");
        registration.addLast("Kumar");

        System.out.println("Registration Queue: " + registration);

        System.out.println("First Student: " + registration.removeFirst());
        System.out.println("Last Student: " + registration.removeLast());


        // 3. HashMap - Student ID and marks
        System.out.println("\n3. HASHMAP");

        HashMap<Integer, Integer> marks = new HashMap<>();

        marks.put(101, 85);
        marks.put(102, 95);
        marks.put(103, 75);
        marks.put(104, 90);

        System.out.println("Student Marks: " + marks);


        // 4. PriorityQueue - Highest marks first
        System.out.println("\n4. PRIORITY QUEUE");

        PriorityQueue<Map.Entry<Integer, Integer>> ranking =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(b.getValue(), a.getValue())
            );

        ranking.addAll(marks.entrySet());

        while (!ranking.isEmpty()) {

            Map.Entry<Integer, Integer> entry = ranking.poll();

            System.out.println(
                "Student ID: " + entry.getKey()
                + " Marks: " + entry.getValue()
            );
        }


        // 5. HashSet - Unique email IDs
        System.out.println("\n5. HASHSET");

        HashSet<String> emails = new HashSet<>();

        emails.add("arun@gmail.com");
        emails.add("bala@gmail.com");
        emails.add("kumar@gmail.com");
        emails.add("arun@gmail.com");

        System.out.println("Unique Emails: " + emails);


        // 6. Stack - Recently entered students
        System.out.println("\n6. STACK");

        Stack<String> recentStudents = new Stack<>();

        recentStudents.push("Arun");
        recentStudents.push("Bala");
        recentStudents.push("Kumar");

        System.out.println("Recently Entered: " + recentStudents.peek());

        System.out.println("Removed Student: " + recentStudents.pop());


        // 7. TreeSet - Sorted roll numbers
        System.out.println("\n7. TREESET");

        TreeSet<Integer> rollNumbers = new TreeSet<>();

        rollNumbers.add(104);
        rollNumbers.add(101);
        rollNumbers.add(103);
        rollNumbers.add(102);
        rollNumbers.add(101);

        System.out.println("Sorted Roll Numbers: " + rollNumbers);


        // 8. TreeMap - Student details
        System.out.println("\n8. TREEMAP");

        TreeMap<Integer, String> studentDetails = new TreeMap<>();

        studentDetails.put(103, "Kumar");
        studentDetails.put(101, "Arun");
        studentDetails.put(104, "Ravi");
        studentDetails.put(102, "Bala");

        for (Map.Entry<Integer, String> entry : studentDetails.entrySet()) {

            System.out.println(
                "Roll Number: " + entry.getKey()
                + " Student: " + entry.getValue()
            );
        }

    }
}

