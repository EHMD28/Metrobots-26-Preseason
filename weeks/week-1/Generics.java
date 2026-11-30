
// Imports let us use classes that are part of Java's standard library. We will
// explain them in detail in lesson 13.
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Generics let a class or method work with many different types while still
 * keeping the type checking that Java gives you. The type is written in angle
 * brackets, such as `ArrayList<String>`, which reads as "an ArrayList of
 * Strings". Without generics, a collection would have to store plain Objects,
 * and you would have to cast every value you took out, with no warning if you
 * put
 * in the wrong type. With generics, the compiler catches those mistakes before
 * your code ever runs.
 */
public class Generics {
    // A class that holds a single value of any type.
    static class Box<T> {
        private T value;

        Box(T value) {
            this.value = value;
        }

        T get() {
            return value;
        }

        void set(T value) {
            this.value = value;
        }
    }

    // A class can have more than one type parameter.
    static class Pair<A, B> {
        private final A first;
        private final B second;

        Pair(A first, B second) {
            this.first = first;
            this.second = second;
        }

        A getFirst() {
            return first;
        }

        B getSecond() {
            return second;
        }
    }

    @SuppressWarnings("unused") // Ignore this. This is just so Java doesn't warn me about declaring variables
                                // that aren't referenced.
    public static void main(String[] args) {
        /*
         * Using Generic Classes
         * The most common generic classes are collections, which store groups of
         * objects. Unlike an array, an ArrayList can grow and shrink. The type inside
         * the brackets is the type of element it holds. On the right side, you can
         * leave the brackets empty (`<>`, known as the diamond operator) and Java will
         * fill in the type for you.
         */
        ArrayList<String> teams = new ArrayList<>();
        teams.add("254");
        teams.add("1678");
        teams.add("971");
        String first = teams.get(0); // "254". No cast needed, since Java knows these are Strings.
        int size = teams.size(); // 3
        boolean has = teams.contains("971"); // true
        teams.remove("1678");
        // teams.add(254); // Error! This is a list of Strings, so an int isn't allowed.
        for (String team : teams) {
            System.out.println(team);
        }
        // It is good style to declare the variable using the more general List
        // interface. That way you can swap in a different kind of list later.
        List<String> names = new ArrayList<>();
        // A HashMap stores pairs of keys and values, and takes two type parameters. You
        // look
        // up a value using its key.
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 10);
        scores.put("Bob", 7);
        int aliceScore = scores.get("Alice"); // 10
        boolean hasCarol = scores.containsKey("Carol"); // false
        /*
         * Wrapper Classes
         * Generics only work with objects, not with primitive types. So you can't write
         * `ArrayList<int>`. Instead, each primitive has a matching wrapper class:
         * int is Integer, double is Double, boolean is Boolean, char is Character,
         * and so on. Java automatically converts back and forth, which is called
         * autoboxing.
         */
        List<Integer> numbers = new ArrayList<>();
        numbers.add(5); // The int 5 is automatically boxed into an Integer.
        int number = numbers.get(0); // And automatically unboxed back.
        List<Double> speeds = new ArrayList<>();
        /*
         * Writing Generic Classes
         * To make your own, add a type parameter in angle brackets after the class
         * name. By convention, it is a single capital letter: T for "type", E for
         * "element", K for "key", and V for "value". Inside the class, you can use it
         * as if it were a real type. Box and Pair are declared at the bottom of the
         * file.
         */
        Box<String> stringBox = new Box<>("Hello");
        String contents = stringBox.get(); // "Hello"
        Box<Integer> intBox = new Box<>(42);
        int answer = intBox.get(); // 42
        // Box<Integer> wrong = new Box<>("Hello"); // Error! "Hello" is not an Integer.
        Pair<String, Integer> pair = new Pair<>("Alice", 10);
        String key = pair.getFirst(); // "Alice"
        int value = pair.getSecond(); // 10
        /*
         * Generic Methods
         * Methods can have their own type parameters, declared in angle brackets before
         * the return type. Java usually works out the type from the arguments.
         */
        List<String> items = List.of("a", "b", "c");
        printAll(items);
        List<Integer> nums = List.of(1, 2, 3);
        printAll(nums); // The same method works with a different type.
        String lastItem = last(items); // "c"
        /*
         * Bounded Types
         * Sometimes you need to limit which types can be used. `T extends Number` means
         * that T must be Number or one of its subclasses, such as Integer or Double.
         * This lets you call Number's methods on a T. The same syntax works with
         * interfaces: `T extends Comparable<T>` means that T can be compared to other
         * Ts, which is how you can write a maximum function for any comparable type.
         */
        double total = sum(List.of(1, 2, 3)); // 6.0
        double total2 = sum(List.of(1.5, 2.5)); // 4.0
        // sum(List.of("a", "b")); // Error! String is not a Number.
        int biggestInt = max(3, 7); // 7
        String biggestString = max("apple", "banana"); // "banana"
        // NOTE: You may see code that uses generic classes without the angle brackets,
        // like `ArrayList list = new ArrayList();`. These are called raw types. They
        // turn off all of the type checking, so you should never use them.
    }

    static <T> void printAll(List<T> list) {
        for (T item : list) {
            System.out.println(item);
        }
    }

    static <T> T last(List<T> list) {
        return list.get(list.size() - 1);
    }

    static double sum(List<? extends Number> numbers) {
        // The `?` is a wildcard meaning "some unknown type". Here, it means a list
        // of any kind of Number.
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }

    static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b; // compareTo() is negative, zero, or positive.
    }
}
