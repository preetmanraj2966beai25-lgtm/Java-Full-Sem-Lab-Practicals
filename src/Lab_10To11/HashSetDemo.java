package Lab_10To11;


import java.util.HashSet;

public class HashSetDemo {

    public void performOperations() {

        HashSet<String> set = new HashSet<>();

        // Adding elements
        set.add("Kiwi");
        set.add("Papaya");
        set.add("Peach");
        set.add("Kiwi");

        System.out.println("HashSet: " + set);

        // Removing element
        set.remove("Papaya");

        System.out.println("After removing: " + set);

        // Searching element
        if (set.contains("Kiwi")) {
            System.out.println("Kiwi is found");
        } else {
            System.out.println("Kiwi is not found");
        }
    }
}
