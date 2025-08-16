package Task8_2;

public class Main {
    public static void main(String[] args) {
        String[] testStrings = {
                "Hello",
                "Hello123",
                "abc",
                "ABC",
                "Hello World",
                "test@example",
                "",
                null,
                "abcDEF"
        };

        for (String test : testStrings) {
            System.out.println("\"" + test + "\" contains only alphabets: " +
                    AlphabetChecker.containsOnlyAlphabets(test));
        }
    }
}
