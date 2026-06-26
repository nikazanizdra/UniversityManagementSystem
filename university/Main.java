package university;

import university.entities.*;
import university.enums.*;
import university.services.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentService studentService = new StudentService();
        TeacherService teacherService = new TeacherService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        // Тестові дані

        Teacher teacher1 = new Teacher(
                1,
                "Іван Петренко",
                "ivan@gmail.com",
                TeacherPosition.PROFESSOR
        );

        teacherService.addTeacher(teacher1);

        Teacher teacher2 = new Teacher(
                2,
                "Оксана Мельник",
                "oksana@gmail.com",
                TeacherPosition.LECTURER
        );

        teacherService.addTeacher(teacher2);

        Teacher teacher3 = new Teacher(
                3,
                "Андрій Коваленко",
                "andrii@gmail.com",
                TeacherPosition.ASSISTANT
        );

        teacherService.addTeacher(teacher3);

        Student student1 = new Student(
                1,
                "Марія Іваненко",
                "maria@gmail.com",
                2,
                StudentStatus.ACTIVE
        );

        studentService.addStudent(student1);

        Student student2 = new Student(
                2,
                "Олена Коваль",
                "olena@gmail.com",
                1,
                StudentStatus.ACTIVE
        );

        studentService.addStudent(student2);

        Student student3 = new Student(
                3,
                "Олександр Заїка",
                "alex@gmail.com",
                3,
                StudentStatus.ACTIVE
        );

        studentService.addStudent(student3);

        Student student4 = new Student(
                4,
                "Альона Якименко",
                "lela@gmail.com",
                4,
                StudentStatus.ON_LEAVE
        );

        studentService.addStudent(student4);

        Course course1 = new Course(
                1,
                "Java",
                5,
                teacher1
        );

        courseService.addCourse(course1);

        Course course2 = new Course(
                2,
                "Алгоритми",
                4,
                teacher2
        );

        courseService.addCourse(course2);

        Course course3 = new Course(
                3,
                "Бази даних",
                5,
                teacher3
        );

        courseService.addCourse(course3);

        Enrollment enrollment1 = new Enrollment(
                student1,
                course1,
                "Осінь 2025"
        );

        enrollmentService.addEnrollment(enrollment1);

        Enrollment enrollment2 = new Enrollment(
                student2,
                course2,
                "Осінь 2025"
        );

        enrollment2.setGrade(Grade.A);
        enrollment2.markAsPaid();
        enrollmentService.addEnrollment(enrollment2);

        Enrollment enrollment3 = new Enrollment(
                student3,
                course3,
                "Осінь 2025"
        );

        enrollment3.setGrade(Grade.B);
        enrollmentService.addEnrollment(enrollment3);

        while (true) {

            System.out.println("\n===== UNIVERSITY MANAGEMENT SYSTEM =====");
            System.out.println("1. Студенти");
            System.out.println("2. Викладачі");
            System.out.println("3. Курси");
            System.out.println("4. Зарахування");
            System.out.println("5. Звіти / Пошук");
            System.out.println("0. Вихід");

            int choice;

            try {

                choice = Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Помилка вводу!");

                continue;

            }

            switch (choice) {

                case 1:

                    studentMenu(scanner, studentService);

                    break;

                case 2:

                    teacherMenu(scanner, teacherService);

                    break;

                case 3:

                    courseMenu(
                            scanner,
                            courseService,
                            teacherService
                    );

                    break;

                case 4:
                    enrollmentMenu(
                            scanner,
                            studentService,
                            courseService,
                            enrollmentService
                    );
                    break;

                case 5:

                    reportMenu(
                            scanner,
                            studentService,
                            enrollmentService
                    );

                    break;

                case 0:

                    System.out.println("До побачення!");

                    return;

                default:

                    System.out.println("Невірний вибір");

            }

        }

    }

    public static void studentMenu(Scanner scanner, StudentService studentService) {

        while (true) {

            System.out.println("1. Показати всіх");
            System.out.println("2. Додати студента");
            System.out.println("3. Оновити студента");
            System.out.println("4. Видалити студента");
            System.out.println("5. Змінити статус");
            System.out.println("6. Фільтр по статусу");
            System.out.println("7. Фільтр по року навчання");
            System.out.println("8. Сортування по ПІБ (bubble sort)");
            System.out.println("0. Назад");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Помилка вводу!");
                continue;
            }

            switch (choice) {

                case 1:
                    studentService.showAllStudents();
                    break;

                case 2:
                    try {

                        System.out.print("ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.print("ПІБ: ");
                        String name = scanner.nextLine();

                        System.out.print("Email: ");
                        String email = scanner.nextLine();

                        System.out.print("Рік навчання: ");
                        int year = Integer.parseInt(scanner.nextLine());

                        Student student = new Student(
                                id,
                                name,
                                email,
                                year,
                                StudentStatus.ACTIVE
                        );

                        studentService.addStudent(student);

                        System.out.println("Студент доданий.");

                    } catch (Exception e) {
                        System.out.println("Помилка: " + e.getMessage());
                    }

                    break;

                case 3:

                    System.out.print("ID студента: ");
                    int updateId = Integer.parseInt(scanner.nextLine());

                    System.out.print("Новий ПІБ: ");
                    String newName = scanner.nextLine();

                    System.out.print("Новий email: ");
                    String newEmail = scanner.nextLine();

                    System.out.print("Новий рік навчання: ");
                    int newYear = Integer.parseInt(scanner.nextLine());

                    studentService.updateStudent(
                            updateId,
                            newName,
                            newEmail,
                            newYear
                    );

                    break;

                case 4:
                    System.out.print("ID студента: ");
                    int deleteId = Integer.parseInt(scanner.nextLine());
                    studentService.deleteStudent(deleteId);
                    System.out.println("Видалено (якщо існував).");
                    break;

                case 5:
                    System.out.print("ID студента: ");
                    int sid = Integer.parseInt(scanner.nextLine());

                    System.out.println("Новий статус: ACTIVE / ON_LEAVE / EXPELLED / GRADUATED");
                    StudentStatus status = StudentStatus.valueOf(scanner.nextLine());

                    studentService.changeStatus(sid, status);

                    break;

                case 6:
                    System.out.println("Статус для фільтра:");
                    StudentStatus filterStatus = StudentStatus.valueOf(scanner.nextLine());

                    Student[] students = studentService.getStudents();

                    for (int i = 0; i < studentService.getCount(); i++) {
                        if (students[i].getStatus() == filterStatus) {
                            System.out.println(students[i]);
                        }
                    }

                    break;

                case 7:
                    System.out.print("Рік навчання: ");
                    int yearFilter = Integer.parseInt(scanner.nextLine());

                    Student[] all = studentService.getStudents();

                    for (int i = 0; i < studentService.getCount(); i++) {
                        if (all[i].getStudyYear() == yearFilter) {
                            System.out.println(all[i]);
                        }
                    }

                    break;

                case 8:
                    bubbleSortStudents(studentService);
                    System.out.println("Відсортовано.");
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Невірний вибір");
            }
        }
    }

    public static void bubbleSortStudents(StudentService service) {

        Student[] arr = service.getStudents();
        int n = service.getCount();

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j].getFullName()
                        .compareTo(arr[j + 1].getFullName()) > 0) {

                    Student temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void enrollmentMenu(
            Scanner scanner,
            StudentService studentService,
            CourseService courseService,
            EnrollmentService enrollmentService) {

        while (true) {

            System.out.println("\n===== ЗАРАХУВАННЯ =====");
            System.out.println("1. Показати всі");
            System.out.println("2. Створити зарахування");
            System.out.println("3. Поставити оцінку");
            System.out.println("4. Транскрипт студента");
            System.out.println("5. GPA студента");
            System.out.println("6. Позначити оплату");
            System.out.println("7. Неоплачені курси");
            System.out.println("0. Назад");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:

                    enrollmentService.showAllEnrollments();

                    break;

                case 2:

                    System.out.print("ID студента: ");
                    int studentId = Integer.parseInt(scanner.nextLine());

                    System.out.print("ID курсу: ");
                    int courseId = Integer.parseInt(scanner.nextLine());

                    System.out.print("Семестр: ");
                    String semester = scanner.nextLine();

                    Enrollment enrollment = new Enrollment(
                            studentService.findById(studentId),
                            courseService.findById(courseId),
                            semester
                    );

                    enrollmentService.addEnrollment(enrollment);

                    break;

                case 3:

                    enrollmentService.showAllEnrollments();

                    System.out.print("Номер зарахування: ");
                    int index = Integer.parseInt(scanner.nextLine());

                    System.out.println("Введіть оцінку (A, B, C, D, F):");
                    Grade grade = Grade.valueOf(scanner.nextLine());

                    enrollmentService.setGrade(index, grade);

                    break;

                case 4:

                    System.out.print("ID студента: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    enrollmentService.printTranscript(
                            studentService.findById(id)
                    );

                    break;

                case 5:

                    System.out.print("ID студента: ");
                    int sid = Integer.parseInt(scanner.nextLine());

                    double gpa = enrollmentService.calculateStudentGPA(
                            studentService.findById(sid)
                    );

                    System.out.println("GPA = " + gpa);

                    break;

                case 6:

                    enrollmentService.showAllEnrollments();

                    System.out.print("Номер зарахування: ");
                    int paidIndex = Integer.parseInt(scanner.nextLine());

                    enrollmentService.markAsPaid(paidIndex);

                    break;

                case 7:

                    enrollmentService.showUnpaidEnrollments();

                    break;

                case 0:

                    return;

                default:

                    System.out.println("Невірний вибір");

            }
        }
    }

    public static void teacherMenu(
            Scanner scanner,
            TeacherService teacherService) {

        while (true) {

            System.out.println("\n===== ВИКЛАДАЧІ =====");
            System.out.println("1. Показати всіх");
            System.out.println("2. Додати викладача");
            System.out.println("3. Оновити викладача");
            System.out.println("4. Видалити викладача");
            System.out.println("0. Назад");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:

                    teacherService.showAllTeachers();

                    break;

                case 2:

                    System.out.print("ID: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    System.out.print("ПІБ: ");
                    String name = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.println("Посада (ASSISTANT, LECTURER, PROFESSOR):");
                    TeacherPosition position =
                            TeacherPosition.valueOf(scanner.nextLine());

                    Teacher teacher = new Teacher(
                            id,
                            name,
                            email,
                            position
                    );

                    teacherService.addTeacher(teacher);

                    break;

                case 3:

                    System.out.print("ID викладача: ");
                    int updateId = Integer.parseInt(scanner.nextLine());

                    System.out.print("Новий ПІБ: ");
                    String newName = scanner.nextLine();

                    System.out.print("Новий email: ");
                    String newEmail = scanner.nextLine();

                    System.out.println("Нова посада:");
                    TeacherPosition newPosition =
                            TeacherPosition.valueOf(scanner.nextLine());

                    teacherService.updateTeacher(
                            updateId,
                            newName,
                            newEmail,
                            newPosition
                    );

                    break;

                case 4:

                    System.out.print("ID викладача: ");
                    int teacherId = Integer.parseInt(scanner.nextLine());

                    teacherService.deleteTeacher(teacherId);

                    break;

                case 0:

                    return;

            }

        }

    }

    public static void courseMenu(
            Scanner scanner,
            CourseService courseService,
            TeacherService teacherService) {

        while (true) {

            System.out.println("\n===== КУРСИ =====");
            System.out.println("1. Показати всі");
            System.out.println("2. Додати курс");
            System.out.println("3. Оновити курс");
            System.out.println("4. Видалити курс");
            System.out.println("5. Фільтр за викладачем");
            System.out.println("6. Фільтр за кредитами");
            System.out.println("0. Назад");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:

                    courseService.showAllCourses();

                    break;

                case 2:

                    System.out.print("ID курсу: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    System.out.print("Назва: ");
                    String title = scanner.nextLine();

                    System.out.print("Кредити: ");
                    int credits = Integer.parseInt(scanner.nextLine());

                    System.out.print("ID викладача: ");
                    int teacherId = Integer.parseInt(scanner.nextLine());

                    Teacher teacher = teacherService.findById(teacherId);

                    if (teacher == null) {

                        System.out.println("Викладача не знайдено.");
                        break;

                    }

                    Course course = new Course(
                            id,
                            title,
                            credits,
                            teacher
                    );

                    courseService.addCourse(course);

                    break;

                case 3:

                    System.out.print("ID курсу: ");
                    int updateId = Integer.parseInt(scanner.nextLine());

                    System.out.print("Нова назва: ");
                    String newTitle = scanner.nextLine();

                    System.out.print("Нові кредити: ");
                    int newCredits = Integer.parseInt(scanner.nextLine());

                    System.out.print("ID нового викладача: ");
                    int newTeacherId = Integer.parseInt(scanner.nextLine());

                    Teacher newTeacher = teacherService.findById(newTeacherId);

                    if (newTeacher == null) {

                        System.out.println("Викладача не знайдено.");
                        break;

                    }

                    courseService.updateCourse(
                            updateId,
                            newTitle,
                            newCredits,
                            newTeacher
                    );

                    break;

                case 4:

                    System.out.print("ID курсу: ");
                    int courseId = Integer.parseInt(scanner.nextLine());

                    courseService.deleteCourse(courseId);

                    break;

                case 5:

                    System.out.print("ID викладача: ");
                    int filterTeacherId = Integer.parseInt(scanner.nextLine());

                    courseService.showCoursesByTeacher(filterTeacherId);

                    break;

                case 6:

                    System.out.print("Кількість кредитів: ");
                    int filterCredits = Integer.parseInt(scanner.nextLine());

                    courseService.showCoursesByCredits(filterCredits);

                    break;

                case 0:

                    return;

                default:

                    System.out.println("Невірний вибір");

            }

        }

    }

    public static void reportMenu(
            Scanner scanner,
            StudentService studentService,
            EnrollmentService enrollmentService) {

        while (true) {

            System.out.println("\n===== ЗВІТИ =====");
            System.out.println("1. Пошук студента");
            System.out.println("2. Неоплачені курси");
            System.out.println("3. Топ студентів за GPA");
            System.out.println("4. Середній GPA");
            System.out.println("0. Назад");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Пошук: ");
                    String query = scanner.nextLine();

                    studentService.searchStudent(query);

                    break;

                case 2:

                    enrollmentService.showUnpaidEnrollments();

                    break;

                case 3:

                    System.out.print("Скільки студентів показати? ");
                    int topN = Integer.parseInt(scanner.nextLine());

                    printTopStudents(
                            studentService,
                            enrollmentService,
                            topN
                    );

                    break;

                case 4:

                    System.out.println(
                            "Середній GPA = "
                                    + enrollmentService.calculateAverageGPA()
                    );

                    break;

                case 0:

                    return;

            }

        }

    }

    public static void printTopStudents(
            StudentService studentService,
            EnrollmentService enrollmentService,
            int topN) {

        Student[] students = studentService.getStudents();
        int count = studentService.getCount();

        for (int i = 0; i < count - 1; i++) {

            for (int j = 0; j < count - i - 1; j++) {

                double gpa1 =
                        enrollmentService.getStudentGPA(
                                students[j].getId()
                        );

                double gpa2 =
                        enrollmentService.getStudentGPA(
                                students[j + 1].getId()
                        );

                if (gpa1 < gpa2) {

                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;

                }

            }

        }

        for (int i = 0; i < Math.min(topN, count); i++) {

            System.out.println(
                    students[i].getFullName()
                            + " | GPA = "
                            + enrollmentService.getStudentGPA(
                            students[i].getId()
                    )
            );

        }

    }

}