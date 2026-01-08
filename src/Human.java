public class Human {

    // 2) 3 basic attributes (int, String, boolean)
    private int age;
    private String name;
    private boolean isMale;

    // 5) Constructor
    public Human(int age, String name, boolean isMale) {
        this.age = age;
        this.name = name;
        this.isMale = isMale;
    }

    // 6) Getters and setters
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isMale() {
        return isMale;
    }

    public void setMale(boolean male) {
        isMale = male;
    }

    // 7) Common methods
    public void introduce() {
        System.out.println("Hi, my name is " + name);
    }

    public String getRole() {
        return "I am a human";
    }
}
