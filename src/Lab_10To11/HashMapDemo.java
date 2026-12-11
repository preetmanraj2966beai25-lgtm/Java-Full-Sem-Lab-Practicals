package Lab_10To11;

import java.util.HashMap;

public class HashMapDemo {

    public void performOperations() {

        HashMap<Integer, String> map = new HashMap<>();

        // Adding elements
        map.put(101, "lemon");
        map.put(102, "rice");
        map.put(103, "rahul");

        System.out.println("HashMap: " + map);

        // Removing element
        map.remove(102);

        System.out.println("After removing: " + map);

        // Searching key
        if (map.containsKey(101)) {
            System.out.println("Key 101 is found");
        } else {
            System.out.println("Key 101 is not found");
        }

        // Accessing value
        System.out.println("Student name: " + map.get(101));
    }
}
