public class Student extends Human {

    // 3) 2 unique attributes (String, float)
    private String major;
    private float gpa;

    // 5) Constructor + super
    public Student(int age, String name, boolean isMale,
                   String major, float gpa) {
        super(age, name, isMale);
        this.major = major;
        this.gpa = gpa;
    }

    // 6) Getters and setters
    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public float getGpa() {
        return gpa;
    }

    public void setGpa(float gpa) {
        this.gpa = gpa;
    }

    // 7) Overridden method
    @Override
    public String getRole() {
        return "I am a student";
    }
}
