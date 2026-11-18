package testing;

public class App {
    public static void main(String[] args) {
        /* Integers (range is -2^n to (2^n - 1)) */
        byte a = 100; // 8 bits [-128, 127]
        short b = 1_000; // 16 bits [-32,768, 32,767]
        int c = 1_000_000; // 32 bits [-4,294,967,296, -4,294,967,295]
        long d = 1_000_000_000; // 64 bits [-2^64, 2^64 - 1]
        System.out.println(a + b); // addition
        System.out.println(b - c); // subraction
        System.out.println(c * d); // multiplication
        System.out.println(d / a); // division
        System.out.println(a % 2 == 0); // modulo
        /* Decimals */
        float e = 2.71828f;
        double pi = 3.14159;
        System.out.println(e);
        System.out.println(pi);
        /* Boolean */
        boolean isBlue = false; // Can store `true` or `false`.
        boolean isDog = true;
        System.out.println(isBlue && isDog); // AND operator. false
        System.out.println(isBlue || isDog); // OR operator. true
        System.out.println(!isBlue); // NOT operator. true
        /* Text */
        char ch = 'ö'; // Char can store any 16-bit unicode character.
        String s = "All your base are belong to us.";
        System.out.println(ch);
        System.out.println(s);
    }
}
