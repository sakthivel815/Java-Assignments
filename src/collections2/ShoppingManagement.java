package collections2;

import java.util.*;

public class ShoppingManagement {
    public static void main(String[] args) {

        // 1. ArrayList - Customer orders
        System.out.println("1. ARRAYLIST");

        ArrayList<String> orders = new ArrayList<>();

        orders.add("Laptop");
        orders.add("Mobile");
        orders.add("Headphones");
        orders.add("Keyboard");

        System.out.println("Customer Orders: " + orders);


        // 2. Deque - Pending orders
        System.out.println("\n2. DEQUE");

        Deque<String> pendingOrders = new ArrayDeque<>();

        pendingOrders.addFirst("Order 101");
        pendingOrders.addLast("Order 102");
        pendingOrders.addLast("Order 103");

        System.out.println("Pending Orders: " + pendingOrders);

        System.out.println("First Order: " + pendingOrders.removeFirst());
        System.out.println("Last Order: " + pendingOrders.removeLast());


        // 3. HashMap - Order ID and details
        System.out.println("\n3. HASHMAP");

        HashMap<Integer, String> orderDetails = new HashMap<>();

        orderDetails.put(101, "Laptop");
        orderDetails.put(102, "Mobile");
        orderDetails.put(103, "Headphones");

        System.out.println("Order Details: " + orderDetails);


        // 4. PriorityQueue - Order priority
        System.out.println("\n4. PRIORITY QUEUE");

        PriorityQueue<Integer> priorityOrders = new PriorityQueue<>();

        priorityOrders.add(3);
        priorityOrders.add(1);
        priorityOrders.add(2);

        while (!priorityOrders.isEmpty()) {

            System.out.println(
                "Processing Order Priority: " + priorityOrders.poll()
            );
        }


        // 5. HashSet - Unique customer IDs
        System.out.println("\n5. HASHSET");

        HashSet<Integer> customerIds = new HashSet<>();

        customerIds.add(501);
        customerIds.add(502);
        customerIds.add(503);
        customerIds.add(501);

        System.out.println("Unique Customer IDs: " + customerIds);


        // 6. Stack - Cancelled orders
        System.out.println("\n6. STACK");

        Stack<String> cancelledOrders = new Stack<>();

        cancelledOrders.push("Order 101");
        cancelledOrders.push("Order 102");
        cancelledOrders.push("Order 103");

        System.out.println("Recently Cancelled: " + cancelledOrders.peek());

        System.out.println("Removed Order: " + cancelledOrders.pop());


        // 7. TreeSet - Sorted product IDs
        System.out.println("\n7. TREESET");

        TreeSet<Integer> productIds = new TreeSet<>();

        productIds.add(305);
        productIds.add(301);
        productIds.add(304);
        productIds.add(302);
        productIds.add(301);

        System.out.println("Sorted Product IDs: " + productIds);


        // 8. TreeMap - Sorted order details
        System.out.println("\n8. TREEMAP");

        TreeMap<Integer, String> sortedOrders = new TreeMap<>();

        sortedOrders.put(103, "Headphones");
        sortedOrders.put(101, "Laptop");
        sortedOrders.put(102, "Mobile");

        for (Map.Entry<Integer, String> entry : sortedOrders.entrySet()) {

            System.out.println(
                "Order ID: " + entry.getKey()
                + " Product: " + entry.getValue()
            );
        }

    }
}

