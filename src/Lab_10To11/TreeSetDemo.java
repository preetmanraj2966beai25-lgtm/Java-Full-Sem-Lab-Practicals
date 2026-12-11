package Lab_10To11;


import java.util.TreeSet;

public class TreeSetDemo {

    public void performOperations() {

        TreeSet<Integer> set = new TreeSet<>();

        // Adding elements
        set.add(60);
        set.add(15);
        set.add(45);
        set.add(25);

        System.out.println("TreeSet: " + set);

        // Removing element
        set.remove(25);

        System.out.println("After removing: " + set);

        // Searching element
        if (set.contains(45)) {
            System.out.println("45 is found");
        } else {
            System.out.println("45 is not found");
        }

        // First and last element
        System.out.println("First element: " + set.first());
        System.out.println("Last element: " + set.last());
    }
}
