package Task8_1;

public class StringUtils {


    public static String betterString(String str1, String str2, BetterStringTester tester) {
        if (tester.isBetter(str1, str2)) {
            return str1;
        } else {
            return str2;
        }
    }
}



