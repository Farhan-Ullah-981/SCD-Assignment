public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Ali", "101", new int[]{90, 85, 88}),
            new Student("Sara", "102", new int[]{70, 75, 80}),
            new Student("Umar", "103", new int[]{60, 65, 55})
        };

        for (Student s : students) {
            System.out.println(s.name + ": " + s.average());
        }
    }
}