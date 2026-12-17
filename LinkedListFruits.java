import java.util.LinkedList;

public class LinkedListFruits {
    public static void main(String[] args) {
        LinkedList<String> fruits = new LinkedList<>();

        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Banana");
        fruits.add("Orange");

        System.out.println("Original fruit list: " + fruits);

        fruits.addFirst("Grapes");
        fruits.addLast("Pineapple");
        System.out.println("After adding first and last: " + fruits);

        System.out.println("First fruit: " + fruits.getFirst());
        System.out.println("Last fruit: " + fruits.getLast());

        fruits.removeFirst();
        fruits.removeLast();
        System.out.println("After removing first and last: " + fruits);

        System.out.println("Does Mango exist? " + fruits.contains("Mango"));
        System.out.println("Number of fruits: " + fruits.size());
    }
}
