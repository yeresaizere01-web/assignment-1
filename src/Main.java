import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 9) Create Human object
        Human human = new Human(30, "Alex", true);
        human.introduce();
        System.out.println(human.getRole());

        // 10) Input data using Scanner for Employee
        System.out.print("Enter employee name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();

        System.out.print("Is male (true/false): ");
        boolean isMale = scanner.nextBoolean();

        scanner.nextLine(); // clear buffer

        System.out.print("Enter position: ");
        String position = scanner.nextLine();

        System.out.print("Enter salary: ");
        float salary = scanner.nextFloat();

        // 9) Create Employee object
        Employee employee = new Employee(age, name, isMale, position, salary);

        // 11) Use getters and setters
        employee.setSalary(employee.getSalary() + 1000);

        // 12) Use methods
        employee.introduce();
        System.out.println(employee.getRole());
        System.out.println("Salary: " + employee.getSalary());
        System.out.println("Total employees: " + Employee.employeeCount);

        // 9) Create Student object
        Student student = new Student(20, "Aruzhan", false, "IT", 3.5f);
        student.introduce();
        System.out.println(student.getRole());
    }
}
