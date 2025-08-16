package Task9;

public class Main {
    public static void main(String[] args) {
        String[] words = {
            "Apple", "Ant", "Banana", "Ball", "Cat", "Car", "Dog", "Doll", "Elephant", "Egg", "Fish", "Fan"
        };

        SimpleWordDictionary dictionary = new SimpleWordDictionary(words);

        System.out.println("All letters and their words:");
        dictionary.printAll();

        System.out.println("\nWords starting with 'B':");
        dictionary.printWordsOfLetter('B');

        System.out.println("\nWords starting with 'Z':");
        dictionary.printWordsOfLetter('Z');
    }
}

