package collections2;

import java.util.*;

public class HospitalManagement {
    public static void main(String[] args) {

        // 1. ArrayList - Store patients
        System.out.println("1. ARRAYLIST");

        ArrayList<String> patients = new ArrayList<>();

        patients.add("Arun");
        patients.add("Bala");
        patients.add("Kumar");
        patients.add("Ravi");

        System.out.println("Patient List: " + patients);

        // 2. Deque - Waiting patients
        System.out.println("\n2. DEQUE");

        Deque<String> waiting = new ArrayDeque<>();

        waiting.addFirst("Arun");
        waiting.addLast("Bala");
        waiting.addLast("Kumar");

        System.out.println("Waiting List: " + waiting);

        System.out.println("First Patient: " + waiting.removeFirst());
        System.out.println("Last Patient: " + waiting.removeLast());


        // 3. HashMap - Patient ID and details
        System.out.println("\n3. HASHMAP");

        HashMap<Integer, String> patientDetails = new HashMap<>();

        patientDetails.put(101, "Arun - Fever");
        patientDetails.put(102, "Bala - Cold");
        patientDetails.put(103, "Kumar - Headache");

        System.out.println("Patient Details: " + patientDetails);


        // 4. PriorityQueue - Emergency patients
        System.out.println("\n4. PRIORITY QUEUE");

        PriorityQueue<String> emergency = new PriorityQueue<>();

        emergency.add("3-Kumar");
        emergency.add("1-Arun");
        emergency.add("2-Bala");

        while (!emergency.isEmpty()) {
            System.out.println("Emergency Patient: " + emergency.poll());

        }

        // 5. HashSet - Unique contact numbers
        System.out.println("\n5. HASHSET");

        HashSet<String> contacts = new HashSet<>();

        contacts.add("9876543210");
        contacts.add("9876543211");
        contacts.add("9876543212");
        contacts.add("9876543210");

        System.out.println("Unique Contacts: " + contacts);

        // 6. Stack - Recently visited patients
        System.out.println("\n6. STACK");

        Stack<String> visited = new Stack<>();

        visited.push("Arun");
        visited.push("Bala");
        visited.push("Kumar");

        System.out.println("Recently Visited: " + visited.peek());
        System.out.println("Removed Patient: " + visited.pop());


        // 7. TreeSet - Sorted patient IDs
        System.out.println("\n7. TREESET");

        TreeSet<Integer> patientIds = new TreeSet<>();

        patientIds.add(103);
        patientIds.add(101);
        patientIds.add(102);
        patientIds.add(101);

        System.out.println("Sorted Patient IDs: " + patientIds);

        // 8. TreeMap - Sorted patient details
        System.out.println("\n8. TREEMAP");

        TreeMap<Integer, String> sortedPatients = new TreeMap<>();

        sortedPatients.put(103, "Kumar");
        sortedPatients.put(101, "Arun");
        sortedPatients.put(102, "Bala");

        for (Map.Entry<Integer, String> entry : sortedPatients.entrySet()) {
            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }
    }
}

