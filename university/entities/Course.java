package university.entities;

public class Course {

    private int id;
    private String title;
    private int credits;
    private Teacher teacher;

    public Course(int id,
                  String title,
                  int credits,
                  Teacher teacher) {

        if (credits <= 0) {
            throw new IllegalArgumentException("Кредити повинні бути більше 0");
        }

        this.id = id;
        this.title = title;
        this.credits = credits;
        this.teacher = teacher;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getCredits() {
        return credits;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCredits(int credits) {

        if (credits <= 0) {
            throw new IllegalArgumentException("Кредити повинні бути більше 0");
        }

        this.credits = credits;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    @Override
    public String toString() {
        return "ID курсу = " + id
                + ", Назва = " + title
                + ", Кредити = " + credits
                + ", Викладач = " + teacher.getFullName();
    }
}