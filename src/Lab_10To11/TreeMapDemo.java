package Lab_10To11;

import java.util.TreeMap;

public class TreeMapDemo {

    public void performOperations() {

        TreeMap<Integer, String> map = new TreeMap<>();

        // Adding elements
        map.put(203, "rahul");
        map.put(201, "lemon");
        map.put(202, "rice");

        System.out.println("TreeMap: " + map);

        // Removing element
        map.remove(202);

        System.out.println("After removing: " + map);

        // Searching key
        if (map.containsKey(201)) {
            System.out.println("Key 201 is found");
        } else {
            System.out.println("Key 201 is not found");
        }

        // Accessing value
        System.out.println("Student name: " + map.get(201));
    }
}
