package Task2;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class Task2 {
    public static void main(String[] args) {
        int[] a = new int[1000];
        for (int i = 0; i < 1000; i++) {
            a[i] = (int) (Math.random() * 1000);
        }
        double current = System.nanoTime();

        int min = a[0];
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i];
            }
            if (a[i] > max) {
                max = a[i];
            }


        }
        System.out.println(max);
        System.out.println( System.nanoTime()-current);




        double current1 = System.nanoTime();
        a=Arrays.stream(a).sorted().toArray();
    if (binarySearch(a,max)==-1) System.out.println("target not found");
    else System.out.println("target found "+binarySearch(a,max));

        System.out.println(System.nanoTime()-current1);





    }



    public static int binarySearch(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid] == target) {
                return mid;
            } else if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}