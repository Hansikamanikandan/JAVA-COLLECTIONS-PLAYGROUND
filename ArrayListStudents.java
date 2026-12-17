import java.util.ArrayList;
import java.util.Collections;

public class ArrayListStudents {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        System.out.println("Original list: " + students);

        students.add("Ananya");
        students.add("Bharath");
        students.add("Charan");
        students.add("Divya");
        students.add("Ezhil");

        System.out.println("After insertion: " + students);
        System.out.println("Student found (Divya): " + students.contains("Divya"));
        System.out.println("Student found (Kavin): " + students.contains("Kavin"));

        Collections.sort(students);
        System.out.println("Sorted student list: " + students);

        students.remove("Charan");
        System.out.println("After removing Charan: " + students);

        System.out.println("Student at index 1: " + students.get(1));
        System.out.println("Total students: " + students.size());
    }
}
