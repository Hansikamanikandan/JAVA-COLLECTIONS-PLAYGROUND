import java.util.Stack;

public class StackDoubles {
    public static void main(String[] args) {
        Stack<Double> values = new Stack<>();

        values.push(10.25);
        values.push(20.5);
        values.push(30.75);
        values.push(40.0);

        System.out.println("Double stack: " + values);
        System.out.println("Top value: " + values.peek());

        values.push(50.5);
        System.out.println("After push: " + values);

        System.out.println("Search 20.5: " + values.search(20.5));
        System.out.println("Popped value: " + values.pop());
        System.out.println("Stack after pop: " + values);
        System.out.println("Stack size: " + values.size());
    }
}
