import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetUniqueLanguages {
    public static void main(String[] args) {
        Set<String> languages = new HashSet<>();

        languages.add("Java");
        languages.add("Python");
        languages.add("C");
        languages.add("JavaScript");
        languages.add("Java"); // Duplicate; it will not be added.

        System.out.println("Set of languages: " + languages);
        System.out.println("Contains Python? " + languages.contains("Python"));
        System.out.println("Number of unique languages: " + languages.size());

        languages.remove("C");
        System.out.println("After removing C: " + languages);

        TreeSet<String> sortedLanguages = new TreeSet<>(languages);
        System.out.println("Unique languages in sorted order: " + sortedLanguages);
    }
}
