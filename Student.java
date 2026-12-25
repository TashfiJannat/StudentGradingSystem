package myCode;

public class Student {

    public enum Gender {
        MALE, FEMALE
    }

    private String id;
    private String name;
    private Gender gender;

    private String[] courseNames;
    private int[] grades;

    public Student(String[] courseNames, int[] grades) {
        this.courseNames = courseNames;
        this.grades = grades;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Gender getGender() {
        return gender;
    }

    public int getMinimum() {

        int lowGrade = grades[0];

        for (int grade : grades) {
            if (grade < lowGrade) {
                lowGrade = grade;
            }
        }

        return lowGrade;
    }

    public int getMaximum() {

        int highGrade = grades[0];

        for (int grade : grades) {
            if (grade > highGrade) {
                highGrade = grade;
            }
        }

        return highGrade;
    }

    public double getAverage() {

        int total = 0;

        for (int grade : grades) {
            total += grade;
        }

        return (double) total / grades.length;
    }

    public void outputGrades() {

        System.out.println("\nThe grades are:");

        for (int i = 0; i < grades.length; i++) {

            System.out.println(courseNames[i] + ": " + grades[i]);
        }
    }

    public void outputBarChart() {

        int[] frequency = new int[11];

        for (int grade : grades) {
            frequency[grade / 10]++;
        }

        System.out.println("\nGrade Distribution:");

        for (int count = 0; count < frequency.length; count++) {

            if (count == 10) {
                System.out.printf("%5d: ", 100);
            } else {
                System.out.printf("%02d-%02d: ",count * 10, count * 10 + 9);
            }

            for (int stars = 0; stars < frequency[count]; stars++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    public void processGrades() {

        outputGrades();

        System.out.printf("%nAverage is: %.2f%n", getAverage());

        System.out.println("Lowest grade: " + getMinimum());
        System.out.println("Highest grade: " + getMaximum());

        outputBarChart();
    }

    public void display() {

        System.out.println("\nStudent ID: " + getId());
        System.out.println("Student Name: " + getName());
        System.out.println("Gender: " + getGender());

        processGrades();
    }
}
