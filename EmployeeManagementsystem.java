import java.util.Scanner;

// Base class
class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

// Inheritance
class Employee extends Person {
    int id;
    double salary;

    Employee(int id, String name, double salary) {
        super(name);
        this.id = id;
        this.salary = salary;
    }

    // Method Overloading
    void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    void displayDetails(String msg) {
        System.out.println(msg);
        displayDetails();
    }
}

// Main class
public class EmployeeManagement {

    static double calculateAverage(Employee e[], int n) {
        double total = 0;

        for (int i = 0; i < n; i++) {
            total += e[i].salary;
        }

        return total / n;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number of employees: ");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Invalid number!");
                return;
            }

            // Array of Objects
            Employee e[] = new Employee[n];

            for (int i = 0; i < n; i++) {
                System.out.println("\nEnter Employee " + (i + 1));

                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                System.out.print("Enter Name: ");
                String name = sc.next();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();

                e[i] = new Employee(id, name, salary);
            }

            System.out.println("\nEmployee Details:");

            for (int i = 0; i < n; i++) {
                e[i].displayDetails("Employee " + (i + 1));
            }

            double avg = calculateAverage(e, n);

            System.out.println("\nAverage Salary: " + avg);

        } catch (Exception ex) {
            System.out.println("Invalid Input!");
        }

        sc.close();
    }
}
