package innerClass_Collection;

import java.util.HashMap;
import java.util.Map;

public class EmployeeDetails {
    public static void main(String[] args) {

        HashMap<Integer, String> employee = new HashMap<>();

        employee.put(101, "Arun");
        employee.put(102, "Bala");
        employee.put(103, "Kumar");
        employee.put(104, "Ravi");
        employee.put(105, "Sakthi");

        for (Map.Entry<Integer, String> entry : employee.entrySet()) {
            System.out.println("Employee ID: " + entry.getKey()+ " Employee Name: " + entry.getValue());
        }
    }
}

