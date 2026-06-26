package university.util;

import university.entities.Enrollment;
import university.enums.Grade;

public class GPAUtils {

    public static double calculateGPA(Enrollment[] enrollments, int count) {

        double sum = 0;
        int gradesCount = 0;

        for (int i = 0; i < count; i++) {

            Grade grade = enrollments[i].getGrade();

            switch (grade) {

                case A:
                    sum += 4.0;
                    gradesCount++;
                    break;

                case B:
                    sum += 3.0;
                    gradesCount++;
                    break;

                case C:
                    sum += 2.0;
                    gradesCount++;
                    break;

                case D:
                    sum += 1.0;
                    gradesCount++;
                    break;

                case F:
                    sum += 0.0;
                    gradesCount++;
                    break;

                default:
                    break;
            }

        }

        if (gradesCount == 0) {

            return 0;

        }

        return sum / gradesCount;

    }

}