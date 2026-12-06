package java_concepts.access;

/** Private fields are read or changed through public methods. */
public class Student {
    private final String name;
    private final String rollNumber;
    private int age;

    public Student(String name, String rollNumber, int age) {
        this.name = name;
        this.rollNumber = rollNumber;
        setAge(age);
    }
    public String getName() { return name; }
    public String getRollNumber() { return rollNumber; }
    public int getAge() { return age; }
    public void setAge(int age) {
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative");
        this.age = age;
    }
}
