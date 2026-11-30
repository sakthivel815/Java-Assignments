package innerClass_Collection;

import java.util.ArrayList;

public class StudentList {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Arun");
        students.add("Bala");
        students.add("Kumar");
        students.add("Ravi");
        students.add("Sakthi");

        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i));

        }
    }
}

