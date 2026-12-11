package Lab_4To5;


import java.util.Scanner;

public class StringOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first city: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second city: ");
        String str2 = sc.nextLine();

        // Length operation
        System.out.println("Length of first city: " + str1.length());

        // Substring operation
        if (str1.length() >= 3) {
            System.out.println("First three characters: " + str1.substring(0, 3));
        } else {
            System.out.println("String is too short for substring");
        }

        // Concatenation operation
        String result = str1.concat(str2);

        System.out.println("Combined city names: " + result);

        sc.close();
    }
}
