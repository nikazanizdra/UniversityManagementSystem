package university.entities;

import university.enums.StudentStatus;

public class Student extends Person {

    private int studyYear;
    private StudentStatus status;

    public Student(int id, String fullName, String email,
                   int studyYear, StudentStatus status) {

        super(id, fullName, email);

        if (studyYear < 1) {
            throw new IllegalArgumentException("Рік навчання не може бути меншим за 1");
        }

        this.studyYear = studyYear;
        this.status = status;
    }

    public int getStudyYear() {
        return studyYear;
    }

    public void setStudyYear(int studyYear) {
        if (studyYear < 1) {
            throw new IllegalArgumentException("Рік навчання не може бути меншим за 1");
        }

        this.studyYear = studyYear;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Рік навчання = " + studyYear
                + ", Статус = " + status;
    }
}