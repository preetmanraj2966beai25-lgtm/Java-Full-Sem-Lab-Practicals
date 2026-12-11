package Lab_8To9;


import java.util.ArrayList;

public class ArrayListDemo {

    public void performOperations() {

        ArrayList<String> subjects = new ArrayList<>();

        // Adding elements
        subjects.add("Java");
        subjects.add("Python");
        subjects.add("DBMS");
        subjects.add("Networking");

        System.out.println("ArrayList: " + subjects);

        // Removing an element
        subjects.remove("Python");

        System.out.println("After removing: " + subjects);

        // Searching an element
        if (subjects.contains("DBMS")) {
            System.out.println("DBMS is found");
        } else {
            System.out.println("DBMS is not found");
        }
    }
}
