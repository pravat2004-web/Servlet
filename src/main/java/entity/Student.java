package entity;

public class Student {

    private int id;
    private String name;
    private String email;
    private int regd;
    private String password;

    public Student(int id, String name, String email, int regd, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.regd = regd;
        this.password=password;
    }


    public Student() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRegd() {
        return regd;
    }

    public void setRegd(int regd) {
        this.regd = regd;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", regd=" + regd +
                ", password='" + password + '\'' +
                '}';
    }
}
