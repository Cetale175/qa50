import java.util.*;
public class Main {

    public static void main(String[] args) {

        Set<Student> students = new HashSet<>();

        students.add(new Student("Кирилл", "Java-101", 1,
                Arrays.asList(5, 4, 3, 4)));

        students.add(new Student("Анна", "Java-102", 2,
                Arrays.asList(2, 2, 3, 2)));

        students.add(new Student("Владимир", "Java-103", 1,
                Arrays.asList(5, 5, 4, 5)));

        students.add(new Student("Елена", "Java-104", 3,
                Arrays.asList(3, 3, 4, 3)));

        System.out.println("Студенты 1 курса:");
        printStudents(students, 1);

        removeLowGradeStudents(students);

        System.out.println("\nПосле удаления неуспевающих:");
        students.forEach(System.out::println);

        promoteStudents(students);

        System.out.println("\nПосле перевода на следующий курс:");
        students.forEach(System.out::println);
    }


    public static void removeLowGradeStudents(Set<Student> students) {
        students.removeIf(student -> student.getAverageGrade() < 3);
    }


    public static void promoteStudents(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }


    public static void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }
}

class Student {

    private String name;
    private String group;
    private int course;
    private List<Integer> grades;

    public Student(String name, String group, int course,
                   List<Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    public double getAverageGrade() {
        int sum = 0;

        for (Integer grade : grades) {
            sum += grade;
        }

        return (double) sum / grades.size();
    }

    public String getName() {
        return name;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", group='" + group + '\'' +
                ", course=" + course +
                ", average=" + getAverageGrade() +
                '}';
    }
}