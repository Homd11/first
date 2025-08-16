package Task1;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        System.out.println("Hello World");

        Scanner sc = new Scanner(System.in);


        System.out.println("Please enter a number");
        int a = sc.nextInt();
        System.out.println("the input is " + a);


        System.out.println("Please enter a number of itirations");
        int b = sc.nextInt();

        System.out.println("enter text");

        String s = sc.nextLine();
        String s1 = sc.nextLine();
        if (s1=="") {
            System.out.println("you entered nothing");
            return;
        }


        for (int i = 1; i <= b; i++) {
            System.out.println(s1);


        }



    }
}