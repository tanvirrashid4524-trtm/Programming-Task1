import java.util.Arrays;

class Student {
    private String name;
    private int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + " (" + grade + ")";
    }
}

public class Task1 {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Marta", 82),
                new Student("Jonas", 95),
                new Student("Ieva", 71),
                new Student("Tomas", 88)
        };

        // 5. Sort by name A to Z
        Arrays.sort(students, (a, b) -> a.getName().compareTo(b.getName()));
        System.out.println("By name: " + Arrays.toString(students));

        // 6. Sort by grade highest to lowest
        Arrays.sort(students, (a, b) -> Integer.compare(b.getGrade(), a.getGrade()));
        System.out.println("By grade: " + Arrays.toString(students));
    }
}