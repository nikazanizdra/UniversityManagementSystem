package university.entities;

public class Person {
    protected int id;
    protected String fullName;
    protected String email;

    public Person(int id, String fullName, String email) {

        if (!email.contains("@")) {
            throw new IllegalArgumentException("Неправильний формат email");
        }

        this.id = id;
        this.fullName = fullName;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {

        if (!email.contains("@")) {
            throw new IllegalArgumentException("Неправильний формат email");
        }

        this.email = email;
    }

    @Override
    public String toString() {
        return "ID = " + id +
                ", ПІБ = " + fullName +
                ", Email = " + email;
    }
}
