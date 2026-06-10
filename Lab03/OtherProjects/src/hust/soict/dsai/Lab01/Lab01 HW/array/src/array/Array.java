package array;

import java.util.Arrays;
import java.util.Scanner;


public class Array {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int n = sc.nextInt();
        int[] my_array1 = new int[n];

        for (int i = 0; i < n; i++) {
            my_array1[i] = sc.nextInt();
        }


        Arrays.sort(my_array1);
        System.out.println("Sorted:   " + Arrays.toString(my_array1));

        int sum = 0;
        for (int num : my_array1) {
            sum += num;
        }
        double average = (double) sum / my_array1.length;

        System.out.println("Sum: " + sum);
        System.out.println("Avg: " + average);

        sc.close();
    }
}
