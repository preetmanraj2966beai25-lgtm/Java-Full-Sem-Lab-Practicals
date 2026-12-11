# Java Full Semester Lab Practicals — Variant Examples

This is an Eclipse Java project based on the same lab grouping and class structure as the supplied project. The examples use different names, values, and prompts while keeping the original topics, Java syntax style, package names, and class organization.

## Import into Eclipse

1. Extract this ZIP file.
2. Open Eclipse and choose **File → Import → General → Existing Projects into Workspace**.
3. Select the extracted folder `Java-Full-Sem-Lab-Practicals-Variant` as the root directory.
4. Select the project `JavaFullSemLabPrac`, then click **Finish**.
5. Expand `src` and run the required class using **Run As → Java Application**. Each lab folder is a separate package; run the class named `Main` where present. For Labs 1–3 and 4–5, run `BasicJavaStructure` and `StringOperations` respectively.

The project is configured for Java 21, matching the supplied Eclipse project. Change the JRE System Library in **Project → Properties → Java Build Path** if your installed Java version is different.

## Lab packages

- `Lab_1To3` — variables, data types, input, operators
- `Lab_4To5` — String operations
- `Lab_6To7` — user-defined exception handling
- `Lab_8To9` — ArrayList and LinkedList
- `Lab_10To11` — HashSet, TreeSet, HashMap and TreeMap
- `Lab_12To18` — thread lifecycle, sleep, yield, interrupt and join
- `Lab_19To21` — synchronized banking transactions, thread names and priorities
- `Lab_22To24` — race condition and synchronization
- `Lab_25To27` — producer-consumer using `wait()` and `notify()`
- `Lab_28To33` — JDBC connection, table creation, insert and select
- `Lab_34To38` — JDBC employee table and records
- `Lab_39To49` — JDBC CRUD, DAO, prepared statements, transactions and metadata
- `Lab_50To51` — lambda expressions and method references
- `Lab_52To55` — Stream API operations
- `Lab_56To57` — Stream collectors, grouping, partitioning and statistics
- `Lab_58To60` — generics and file handling

## MySQL setup (only for Labs 28–49)

The JDBC examples use the database `java_lab_db` and MySQL username `lemon`.

1. Open MySQL Workbench and connect with an administrator account (often `root`).
2. Open `mysql_setup.sql`, replace both occurrences of `SET_YOUR_PASSWORD` with the password you want for the MySQL user `lemon`, then execute the script. It creates the database and grants `lemon` access to it.
3. Open each of these Java files:
   - `src/Lab_28To33/DBConnection.java`
   - `src/Lab_34To38/DBConnection.java`
   - `src/Lab_39To49/DBConnection.java`
4. In each file, keep the username as `lemon` and enter the same password you chose in the Java password line:

   ```java
   String url = "jdbc:mysql://localhost:3306/java_lab_db";
   String user = "lemon";
   String password = ""; // Type your chosen MySQL password between the quotes
   ```

5. Download or locate your MySQL Connector/J `.jar`, then in Eclipse use **Project → Properties → Java Build Path → Libraries → Add External JARs** and select it. Add the Connector/J JAR to the project's classpath.
6. Run the required `Main` class in the relevant lab package.

Important: the SQL script should be run with an administrator account, not with `lemon` before the account is created. The password is intentionally left blank in the Java connection files so you can enter your own. The three DBConnection files must use the same password. The non-database practicals do not require MySQL.

## Notes

- The lab packages are independent examples. Run one practical at a time.
- `Lab_58To60` writes `students.txt` in the program's working directory when it runs.
- Thread output order can vary between runs because thread scheduling is controlled by the JVM/operating system.
