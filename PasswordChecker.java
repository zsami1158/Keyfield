import java.util.Locale;
import java.util.Scanner;
import java.util.Set;

public class PasswordChecker {
    private static final int MEDIUM_LENGTH = 12;
    private static final int STRONG_LENGTH = 15;
    private static final Set<String> COMMON_PASSWORDS = Set.of(
            "password", "123456", "qwerty123",
            "password123456789", "letmein", "iloveyou"
    );

    record Result(String rating, String advice) {}
    record TestCase(String name, String input, String expected) {}

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Password Strength Checker");
        System.out.println("Use invented examples only.");

        while (true) {
            System.out.println("\n1. Check a sample password");
            System.out.println("2. Run the 15 built-in tests");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    System.out.print("Enter a sample password: ");
                    if (!scanner.hasNextLine()) {
                        return;
                    }
                    String sample = scanner.nextLine();
                    Result result = evaluate(sample);
                    System.out.println("Rating: " + result.rating());
                    System.out.println("Advice: " + result.advice());
                }
                case "2" -> runTests();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Please choose 0, 1, or 2.");
            }
        }
    }

    static Result evaluate(String password) {
        if (password.isBlank()) {
            return new Result("Invalid", "Enter a non-blank sample.");
        }
        String lowercase = password.toLowerCase(Locale.ROOT);
        if (COMMON_PASSWORDS.contains(lowercase)) {
            return new Result("Weak", "This sample is on the common-password list.");
        }
        if (hasRepeatedPattern(lowercase)) {
            return new Result("Weak", "Avoid repeating the same short pattern.");
        }
        int length = password.codePointCount(0, password.length());
        if (length < MEDIUM_LENGTH) {
            return new Result("Weak", "Use a longer password or passphrase.");
        }
        if (length < STRONG_LENGTH) {
            return new Result("Medium", "Try a passphrase of at least 15 characters.");
        }
        return new Result("Strong", "It passes the basic length and pattern checks.");
    }

    static boolean hasRepeatedPattern(String text) {
        int[] characters = text.codePoints().toArray();
        for (int size = 1; size <= 3; size++) {
            if (characters.length < size * 2 || characters.length % size != 0) {
                continue;
            }
            boolean repeats = true;
            for (int index = size; index < characters.length; index++) {
                if (characters[index] != characters[index % size]) {
                    repeats = false;
                    break;
                }
            }
            if (repeats) {
                return true;
            }
        }
        return false;
    }

    static void runTests() {
        TestCase[] tests = {
                new TestCase("Empty input", "", "Invalid"),
                new TestCase("Spaces only", "   ", "Invalid"),
                new TestCase("Short mixed sample", "Cat!7", "Weak"),
                new TestCase("11 characters", "12345678901", "Weak"),
                new TestCase("12 characters", "paperTower42", "Medium"),
                new TestCase("14 characters", "paperTower2026", "Medium"),
                new TestCase("15 characters", "paperTower2026!", "Strong"),
                new TestCase("Common sample", "password", "Weak"),
                new TestCase("Uppercase common sample", "QWERTY123", "Weak"),
                new TestCase("Long common sample", "Password123456789", "Weak"),
                new TestCase("One-character repeat", "aaaaaaaaaaaaaaaa", "Weak"),
                new TestCase("Two-character repeat", "AbAbAbAbAbAbAbAb", "Weak"),
                new TestCase("Three-character repeat", "SkySkySkySkySky", "Weak"),
                new TestCase("Partial repeat", "SkySkySkySkySun", "Strong"),
                new TestCase("Phrase with spaces", "violet orbit mango drum", "Strong"),
        };
        int passed = 0;
        System.out.printf("%-25s %-10s %-10s %s%n", "Test", "Expected", "Actual", "Status");
        for (TestCase test : tests) {
            String actual = evaluate(test.input()).rating();
            boolean matches = test.expected().equals(actual);
            if (matches) {
                passed++;
            }
            System.out.printf("%-25s %-10s %-10s %s%n",
                    test.name(), test.expected(), actual, matches ? "PASS" : "FAIL");
        }
        System.out.printf("%nPassed %d/%d tests.%n", passed, tests.length);
    }
}
