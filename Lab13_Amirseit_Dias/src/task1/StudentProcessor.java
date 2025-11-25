import java.util.*;
import java.util.stream.Collectors;

public class StudentProcessor {
    static class Student {
        private String name;
        private int age;
        private int course;
        private double gpa;
        public Student(String name, int age, int course, double gpa) {
            this.name = name; this.age = age; this.course = course; this.gpa = gpa;
        }
        public String getName(){ return name; }
        public int getAge(){ return age; }
        public int getCourse(){ return course; }
        public double getGpa(){ return gpa; }
        @Override
        public String toString(){
            return String.format("%s (Курс %d, %d лет, GPA: %.2f)", name, course, age, gpa);
        }
    }

    public static void main(String[] args) {
        List<Student> students = generateStudents();
        System.out.println("=== Студенты с GPA > 3.5 ===");
        students.stream()
            .filter(s -> s.getGpa() > 3.5)
            .forEach(System.out::println);

        System.out.println("\n=== Студенты, отсортированные по имени ===");
        students.stream()
            .sorted(Comparator.comparing(Student::getName))
            .forEach(System.out::println);

        System.out.println("\n=== Имена студентов 3-го курса ===");
        List<String> names3 = students.stream()
            .filter(s -> s.getCourse() == 3)
            .map(Student::getName)
            .collect(Collectors.toList());
        System.out.println(names3);

        double avg = students.stream()
            .mapToDouble(Student::getGpa)
            .average().orElse(0.0);
        System.out.printf("\nСредний GPA всех студентов: %.2f\n", avg);

        students.stream()
            .max(Comparator.comparingDouble(Student::getGpa))
            .ifPresent(s -> System.out.println("\nСтудент с макс GPA: " + s));

        Map<Integer, List<Student>> byCourse = students.stream()
            .collect(Collectors.groupingBy(Student::getCourse));
        System.out.println("\nГруппировка по курсам:");
        byCourse.forEach((k,v) -> System.out.println("Курс " + k + ": " + v.size() + " студентов"));
    }

    private static List<Student> generateStudents() {
        return Arrays.asList(
            new Student("Александр",20,2,3.21),
            new Student("Алиса",19,2,3.85),
            new Student("Дмитрий",21,3,3.92),
            new Student("Елена",18,1,3.67),
            new Student("Иван",21,3,3.10),
            new Student("Мария",20,3,3.55),
            new Student("Ольга",19,1,2.95),
            new Student("Павел",22,4,3.40),
            new Student("Кирилл",20,2,2.78),
            new Student("Наталья",18,1,3.60),
            new Student("Сергей",23,4,3.05),
            new Student("Татьяна",21,3,3.48),
            new Student("Виктор",22,4,2.88),
            new Student("Зоя",19,2,3.72),
            new Student("Роман",20,1,3.33),
            new Student("Людмила",18,1,3.80),
            new Student("Михаил",21,3,3.12),
            new Student("Галина",20,2,2.99),
            new Student("Федор",23,4,3.68),
            new Student("Светлана",19,2,3.44),
            new Student("Егор",20,3,3.27),
            new Student("Ирина",18,1,3.01),
            new Student("Юлия",21,4,3.58),
            new Student("Вера",20,2,3.05),
            new Student("Антон",19,1,2.75)
        );
    }
}