package university.services;

import university.entities.Enrollment;
import university.entities.Student;
import university.enums.Grade;
import university.util.GPAUtils;

public class EnrollmentService {

    private Enrollment[] enrollments = new Enrollment[500];
    private int count = 0;

    public void addEnrollment(Enrollment enrollment) {

        enrollments[count] = enrollment;
        count++;

    }

    public void showAllEnrollments() {

        if (count == 0) {

            System.out.println("Зарахувань немає.");
            return;

        }

        for (int i = 0; i < count; i++) {

            System.out.println(enrollments[i]);

        }

    }

    public Enrollment[] getEnrollments() {
        return enrollments;
    }

    public int getCount() {
        return count;
    }

    public void setGrade(int index, Grade grade) {

        if (index >= 0 && index < count) {

            enrollments[index].setGrade(grade);

        }

    }

    public void printTranscript(Student student) {

        System.out.println("\n=== Транскрипт студента ===");
        System.out.println(student.getFullName());

        for (int i = 0; i < count; i++) {

            if (enrollments[i].getStudent().getId() == student.getId()) {

                System.out.println(enrollments[i]);

            }

        }

    }

    public double calculateStudentGPA(Student student) {

        Enrollment[] temp = new Enrollment[100];
        int tempCount = 0;

        for (int i = 0; i < count; i++) {

            if (enrollments[i].getStudent().getId() == student.getId()) {

                temp[tempCount] = enrollments[i];
                tempCount++;

            }

        }

        return GPAUtils.calculateGPA(temp, tempCount);

    }

    public void showUnpaidEnrollments() {

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (!enrollments[i].isPaid()) {

                System.out.println(enrollments[i]);
                found = true;

            }

        }

        if (!found) {

            System.out.println("Усі курси оплачені.");

        }

    }

    public void markAsPaid(int index) {

        if (index >= 0 && index < count) {

            enrollments[index].markAsPaid();

        }

    }

    public double getStudentGPA(int studentId) {

        Enrollment[] temp = new Enrollment[100];
        int tempCount = 0;

        for (int i = 0; i < count; i++) {

            if (enrollments[i].getStudent().getId() == studentId) {

                temp[tempCount] = enrollments[i];
                tempCount++;

            }

        }

        return GPAUtils.calculateGPA(temp, tempCount);

    }

    public double calculateAverageGPA() {

        return GPAUtils.calculateGPA(
                enrollments,
                count
        );

    }

}