package Task8_1;

public class Main {
    public static void main(String[] args) {
        String string1 = "Hello";
        String string2 = "Ai";


        String longer = StringUtils.betterString(string1, string2, (s1, s2) -> s1.length() >= s2.length());
        System.out.println("Longer string: " + longer);

        String first = StringUtils.betterString(string1, string2, (s1, s2) -> true);
        System.out.println("First string: " + first);

        String alphabetical = StringUtils.betterString(string1, string2, (s1, s2) -> s1.compareTo(s2) < 0);
        System.out.println("Alphabetically first: " + alphabetical);
    }
}