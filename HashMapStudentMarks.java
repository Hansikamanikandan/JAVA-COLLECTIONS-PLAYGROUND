import java.util.HashMap;
import java.util.Map;

public class HashMapStudentMarks {
    public static void main(String[] args) {
        HashMap<Integer, String> studentMarks = new HashMap<>();

        studentMarks.put(101, "Ananya - 92");
        studentMarks.put(102, "Bharath - 85");
        studentMarks.put(103, "Charan - 88");
        studentMarks.put(104, "Divya - 96");

        System.out.println("Student records: " + studentMarks);

        System.out.println("Record for roll number 103: " + studentMarks.get(103));
        System.out.println("Contains roll number 102? " + studentMarks.containsKey(102));
        System.out.println("Contains Divya's record? " + studentMarks.containsValue("Divya - 96"));

        studentMarks.put(102, "Bharath - 90");
        System.out.println("After updating roll number 102: " + studentMarks);

        studentMarks.remove(104);
        System.out.println("After removing roll number 104: " + studentMarks);

        System.out.println("All records:");
        for (Map.Entry<Integer, String> entry : studentMarks.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("Total records: " + studentMarks.size());
    }
}
