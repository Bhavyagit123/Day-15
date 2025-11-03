package com.codegnan.arrays;

import java.util.Scanner;

public class FirstAndLastRollNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input number of roll numbers
        System.out.print("Enter the number of roll numbers: ");
        int n = scanner.nextInt();

        int[] rolls = new int[n];
        System.out.println("Enter the roll numbers:");
        for (int i = 0; i < n; i++) {
            rolls[i] = scanner.nextInt();
        }

        // Create new array with first and last roll numbers
        int[] result = { rolls[0], rolls[n - 1] };

        // Display result
        System.out.println("First and last roll numbers:");
        for (int num : result) {
            System.out.print(num + " ");
        }

        scanner.close();

	}

}
