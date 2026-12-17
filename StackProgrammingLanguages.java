import java.util.Stack;

public class StackProgrammingLanguages {
    public static void main(String[] args) {
        Stack<String> languages = new Stack<>();

        languages.push("C");
        languages.push("Java");
        languages.push("Python");
        languages.push("JavaScript");

        System.out.println("Stack: " + languages);
        System.out.println("Top element (peek): " + languages.peek());
        System.out.println("Search Java: " + languages.search("Java"));

        System.out.println("Removed element (pop): " + languages.pop());
        System.out.println("Stack after pop: " + languages);
        System.out.println("Is stack empty? " + languages.empty());
    }
}
