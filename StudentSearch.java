import java.util.List;

public class StudentSearch {

    public static List<Student> searchByName(List<Student> students, String keyword) {
        return students.stream()
                .filter(s -> s.name().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(101, "Arun", 78),
                new Student(102, "Bhavana", 45),
                new Student(103, "Charan", 92));

        System.out.println(searchByName(students, "an"));
    }
}