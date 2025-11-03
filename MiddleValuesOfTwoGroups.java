package com.codegnan.arrays;

import java.util.Scanner;

public class MiddleValuesOfTwoGroups {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input for first group
        int[] group1 = new int[3];
        System.out.println("Enter roll numbers of first section (3 values):");
        for (int i = 0; i < 3; i++) {
            group1[i] = scanner.nextInt();
        }

        // Input for second group
        int[] group2 = new int[3];
        System.out.println("Enter roll numbers of second section (3 values):");
        for (int i = 0; i < 3; i++) {
            group2[i] = scanner.nextInt();
        }

        // Create result array with middle values
        int[] middleValues = { group1[1], group2[1] };

        // Display result
        System.out.println("Middle roll numbers from each section:");
        for (int val : middleValues) {
            System.out.print(val + " ");
        }

        scanner.close();

	}

}
