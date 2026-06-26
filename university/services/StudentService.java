package university.services;

import university.entities.Student;
import university.enums.StudentStatus;

public class StudentService {

    private Student[] students = new Student[100];
    private int count = 0;

    public void addStudent(Student student) {
        students[count] = student;
        count++;
    }

    public void showAllStudents() {

        if (count == 0) {
            System.out.println("Студентів немає.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(students[i]);
        }
    }

    public Student findById(int id) {

        for (int i = 0; i < count; i++) {

            if (students[i].getId() == id) {
                return students[i];
            }

        }

        return null;
    }

    public void deleteStudent(int id) {

        for (int i = 0; i < count; i++) {

            if (students[i].getId() == id) {

                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }

                students[count - 1] = null;
                count--;

                return;
            }
        }
    }

    public void changeStatus(int id, StudentStatus status) {

        Student student = findById(id);

        if (student != null) {
            student.setStatus(status);
        }
    }

    public int getCount() {
        return count;
    }

    public Student[] getStudents() {
        return students;
    }

    public void searchStudent(String query) {

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (students[i].getFullName().toLowerCase().contains(query.toLowerCase())
                    || students[i].getEmail().toLowerCase().contains(query.toLowerCase())) {

                System.out.println(students[i]);
                found = true;

            }

        }

        if (!found) {
            System.out.println("Нічого не знайдено.");
        }

    }

    public void updateStudent(
            int id,
            String fullName,
            String email,
            int studyYear) {

        Student student = findById(id);

        if (student != null) {

            student.setFullName(fullName);
            student.setEmail(email);
            student.setStudyYear(studyYear);

        } else {

            System.out.println("Студента не знайдено.");

        }

    }

}