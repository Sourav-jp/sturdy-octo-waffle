// ENCAPSULATION + ABSTRACTION
// Abstract base class — defines common properties for any person
public abstract class Person {
    private String name;
    private int    age;
    private String email;

    public Person(String name, int age, String email) {
        this.name  = name;
        this.age   = age;
        this.email = email;
    }

    // Getters
    public String getName()  { return name; }
    public int    getAge()   { return age; }
    public String getEmail() { return email; }

    // Setters with validation
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) this.name = name;
    }
    public void setAge(int age) {
        if (age > 0 && age < 120) this.age = age;
    }
    public void setEmail(String email) {
        if (email != null && email.contains("@")) this.email = email;
        else System.out.println("Invalid email!");
    }

    // Abstract method — every subclass must implement its own display
    public abstract void display();

    @Override
    public String toString() {
        return "Name: " + name + " | Age: " + age + " | Email: " + email;
    }
}
