package myCode;

import java.util.Scanner;

public class StudentApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = input.nextInt();
        input.nextLine();

        Student[] student = new Student[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter ID: ");
            String id = input.nextLine();

            System.out.print("Enter name: ");
            String name = input.nextLine();

            System.out.print("Enter gender (MALE/FEMALE/OTHER): ");
            String gender = input.nextLine();

            System.out.print("Enter number of courses: ");
            int numberOfCourses = input.nextInt();
            input.nextLine();

            String[] courseNames = new String[numberOfCourses];

            int[] grades = new int[numberOfCourses];

            for (int j = 0; j < numberOfCourses; j++) {

                System.out.print("Enter course name: ");
                courseNames[j] = input.nextLine();

                System.out.print("Enter grade for "
                        + courseNames[j] + ": ");

                grades[j] = input.nextInt();
                input.nextLine();
            }

            student[i] = new Student(courseNames, grades);

            student[i].setId(id);
            student[i].setName(name);

            student[i].setGender(Student.Gender.valueOf(gender.toUpperCase()));

            student[i].display();
        }

        input.close();
    }
}
