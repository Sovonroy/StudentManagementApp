package entity;

/**
 * Student entity class
 * @author Sovon Roy
 */
public class Student {
    private int id;
    private String name;
    private String number;
    private String city;

    // Default constructor
    public Student() {}

    // Constructor with ID (for fetching from DB)
    public Student(int id, String name, String number, String city) {
        this.id = id;
        this.name = name;
        this.number = number;
        this.city = city;
    }

    // Constructor without ID (for inserting into DB)
    public Student(String name, String number, String city) {
        this.name = name;
        this.number = number;
        this.city = city;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }

    public String getCity() {
        return city;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setCity(String city) {
        this.city = city;
    }
    
    // toString method for easy printing
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", number='" + number + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}