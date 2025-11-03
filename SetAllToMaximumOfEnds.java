package com.codegnan.arrays;

import java.util.*;

public class SetAllToMaximumOfEnds {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input: marks of 3 tests
        int[] marks = new int[3];
        System.out.println("Enter marks of 3 tests:");
        for (int i = 0; i < 3; i++) {
            marks[i] = scanner.nextInt();
        }

        // Find maximum of first and last test
        int max = Math.max(marks[0], marks[2]);

        // Set all elements to that maximum
        for (int i = 0; i < 3; i++) {
            marks[i] = max;
        }

        // Display result
        System.out.println("Updated marks:");
        for (int m : marks) {
            System.out.print(m + " ");
        }

        scanner.close();

	}

}
