package Lab_8To9;


import java.util.LinkedList;

public class LinkedListDemo {

    public void performOperations() {

        LinkedList<String> cities = new LinkedList<>();

        // Adding elements
        cities.add("Delhi");
        cities.add("Jaipur");
        cities.add("Pune");
        cities.add("Chandigarh");

        System.out.println("LinkedList: " + cities);

        // Adding element at first position
        cities.addFirst("Ludhiana");

        System.out.println("After adding: " + cities);

        // Removing an element
        cities.remove("Jaipur");

        System.out.println("After removing: " + cities);

        // Displaying elements
        System.out.println("Final LinkedList: " + cities);
    }
}

