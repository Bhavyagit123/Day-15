package com.codegnan.arrays;

import java.util.Scanner;

public class ExtendArrayAndKeepLastValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input original array size
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();

        int[] original = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            original[i] = scanner.nextInt();
        }

        // Create new array double the size
        int[] backup = new int[n * 2];

        // Copy last element to the end of new array
        backup[backup.length - 1] = original[original.length - 1];

        // Display result
        System.out.println("Backup array:");
        for (int val : backup) {
            System.out.print(val + " ");
        }

        scanner.close();

	}

}
