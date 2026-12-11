package Lab_56To57;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(

            new Employee(11, "lemon", "Design", 52000),
            new Employee(12, "rice", "Sales", 34000),
            new Employee(13, "rahul", "Design", 62000),
            new Employee(14, "gohan", "Finance", 44000),
            new Employee(15, "lemon", "Sales", 29000)
        );

        // Display all employees
        System.out.println("Employee Records:");

        employees.forEach(System.out::println);

        // 1. Grouping employees by department
        System.out.println("\nGrouping by Department:");

        Map<String, List<Employee>> groups =
            employees.stream().collect(
                Collectors.groupingBy(e -> e.department)
            );

        System.out.println(groups);

        // 2. Partitioning employees by salary
        System.out.println("\nPartitioning by Salary:");

        Map<Boolean, List<Employee>> parts =
            employees.stream().collect(
                Collectors.partitioningBy(e -> e.salary >= 40000)
            );

        System.out.println("Salary 40000 or above: " + parts.get(true));
        System.out.println("Salary below 40000: " + parts.get(false));

        // 3. Counting employees
        long count = employees.stream().collect(
            Collectors.counting()
        );

        System.out.println("\nTotal Employees: " + count);

        // Counting employees in each department
        Map<String, Long> deptCount =
            employees.stream().collect(
                Collectors.groupingBy(
                    e -> e.department,
                    Collectors.counting()
                )
            );

        System.out.println("Department Count: " + deptCount);

        // 4. Summarizing salaries
        DoubleSummaryStatistics stats =
            employees.stream().collect(
                Collectors.summarizingDouble(e -> e.salary)
            );

        System.out.println("\nSalary Summary:");
        System.out.println("Count: " + stats.getCount());
        System.out.println("Sum: " + stats.getSum());
        System.out.println("Average: " + stats.getAverage());
        System.out.println("Minimum: " + stats.getMin());
        System.out.println("Maximum: " + stats.getMax());
    }
}
