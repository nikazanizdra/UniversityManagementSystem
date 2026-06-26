package university.services;

import university.entities.Course;

public class CourseService {

    private Course[] courses = new Course[100];
    private int count = 0;

    public void addCourse(Course course) {

        courses[count] = course;
        count++;

    }

    public void showAllCourses() {

        if (count == 0) {

            System.out.println("Курсів немає.");
            return;

        }

        for (int i = 0; i < count; i++) {

            System.out.println(courses[i]);

        }

    }

    public Course findById(int id) {

        for (int i = 0; i < count; i++) {

            if (courses[i].getId() == id) {

                return courses[i];

            }

        }

        return null;
    }

    public void deleteCourse(int id) {

        for (int i = 0; i < count; i++) {

            if (courses[i].getId() == id) {

                for (int j = i; j < count - 1; j++) {

                    courses[j] = courses[j + 1];

                }

                courses[count - 1] = null;
                count--;

                return;
            }

        }

    }

    public Course[] getCourses() {
        return courses;
    }

    public int getCount() {
        return count;
    }

    public void updateCourse(
            int id,
            String title,
            int credits,
            university.entities.Teacher teacher) {

        Course course = findById(id);

        if (course != null) {

            course.setTitle(title);
            course.setCredits(credits);
            course.setTeacher(teacher);

        } else {

            System.out.println("Курс не знайдено.");

        }

    }

    public void showCoursesByTeacher(int teacherId) {

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (courses[i].getTeacher().getId() == teacherId) {

                System.out.println(courses[i]);
                found = true;

            }

        }

        if (!found) {

            System.out.println("Курсів не знайдено.");

        }

    }

    public void showCoursesByCredits(int credits) {

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (courses[i].getCredits() == credits) {

                System.out.println(courses[i]);
                found = true;

            }

        }

        if (!found) {

            System.out.println("Курсів не знайдено.");

        }

    }

}