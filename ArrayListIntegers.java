import java.util.ArrayList;
import java.util.Collections;

public class ArrayListIntegers {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(45);
        numbers.add(12);
        numbers.add(78);
        numbers.add(23);
        numbers.add(56);

        System.out.println("Original numbers: " + numbers);

        Collections.sort(numbers);
        System.out.println("Ascending order: " + numbers);

        Collections.reverse(numbers);
        System.out.println("Descending order: " + numbers);

        System.out.println("Largest number: " + Collections.max(numbers));
        System.out.println("Smallest number: " + Collections.min(numbers));
        System.out.println("Does 23 exist? " + numbers.contains(23));

        numbers.remove(Integer.valueOf(45));
        System.out.println("After removing 45: " + numbers);
        System.out.println("Total elements: " + numbers.size());
    }
}
