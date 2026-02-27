import java.util.*;

public class Student {
    String firstName;
    String lastName;
    int birthYear;
    ArrayList<Integer> grades;

    public Student(String firstName, String lastName, int birthYear, ArrayList<Integer> grades) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthYear = birthYear;
        this.grades = grades;
    }

    public double getAverage() {
        double sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return grades.size() == 0 ? 0 : sum / grades.size();
    }

    @Override
    public String toString() {
        return firstName + " " + lastName +
                " | Avg: " + getAverage() +
                " | Birth Year: " + birthYear;
    }
}