package Task8_2;
import java.util.function.Predicate;
public class AlphabetChecker {
    private static final Predicate<Character> isLetter = Character::isLetter;

    public static boolean containsOnlyAlphabets(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }

        return str.chars()
                .mapToObj(c -> (char) c)
                .allMatch(isLetter);
    }
}

