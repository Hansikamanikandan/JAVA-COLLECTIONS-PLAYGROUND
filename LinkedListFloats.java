import java.util.Collections;
import java.util.LinkedList;

public class LinkedListFloats {
    public static void main(String[] args) {
        LinkedList<Float> values = new LinkedList<>();

        values.add(12.5f);
        values.add(8.75f);
        values.add(19.25f);
        values.add(4.5f);
        values.add(15.0f);

        System.out.println("Original float list: " + values);

        values.addFirst(2.5f);
        values.addLast(22.75f);
        System.out.println("After insertion: " + values);

        Collections.sort(values);
        System.out.println("Sorted float list: " + values);

        System.out.println("First value: " + values.getFirst());
        System.out.println("Last value: " + values.getLast());

        values.remove(Float.valueOf(8.75f));
        System.out.println("After removing 8.75: " + values);
        System.out.println("Contains 15.0? " + values.contains(15.0f));
    }
}
