package corejava_test;

class Student {
    private int id;
    private String name;

    void setId(int id) {
        this.id = id;
  }

    int getId() {
        return id;
  }

    void setName(String name) {
        this.name = name;
   }

    String getName() {
        return name;
  }
}
public class StudentEncapulation_9 {
    public static void main(String[] args) {

        Student obj = new Student();

        obj.setId(101);
        obj.setName("Sakthivel");

        System.out.println("Student ID: " + obj.getId());
        System.out.println("Student Name: " + obj.getName());
    }
}

