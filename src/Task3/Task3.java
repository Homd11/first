package Task3;

import java.util.StringTokenizer;

public class Task3 {

        public static void main(String[] args) {

            //method 1 string
            String sentence = "iam ahmed , ahmed loves java , ahmed is smart";
            String word = "ahmed";

            String[] words = sentence.split(" ");
            int count = 0;

            for (String w : words) {
                if (w.equals(word)) {
                    count++;
                }
            }

            System.out.println("Occurrences: " + count);





            //method 2 string

            int index = 0, count1 = 0;

            while ((index = sentence.indexOf(word, index)) != -1) {
                count1++;
                index += word.length();
            }

            System.out.println("Occurrences: " + count1);






                    //string tokenizer

            StringTokenizer tokenizer = new StringTokenizer(sentence);
            int count2 = 0;

            while (tokenizer.hasMoreTokens()) {
                if (tokenizer.nextToken().equals(word)) {
                    count2++;
                }
            }

            System.out.println("Occurrences: " + count2);




                }



            }










