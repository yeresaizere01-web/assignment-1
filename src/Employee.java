public class Employee extends Human {

    // 3) 2 unique attributes (String, float)
    private String position;
    private float salary;

    // 8) Static field
    public static int employeeCount = 0;

    // 5) Constructor + super
    public Employee(int age, String name, boolean isMale,
                    String position, float salary) {
        super(age, name, isMale);
        this.position = position;
        this.salary = salary;
        employeeCount++;
    }

    // 6) Getters and setters
    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    // 7) Overridden method
    @Override
    public String getRole() {
        return "I am an employee";
    }
}