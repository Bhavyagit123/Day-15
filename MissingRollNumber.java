package com.codegnan.arrays;

import java.util.Scanner;

public class MissingRollNumber {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input size of array
        System.out.print("Enter the number of roll numbers: ");
        int n = scanner.nextInt();

        int[] rollNumbers = new int[n];
        System.out.println("Enter the roll numbers:");
        for (int i = 0; i < n; i++) {
            rollNumbers[i] = scanner.nextInt();
        }

        // Calculate expected sum of roll numbers (1 to n+1)
        int totalSum = ((n + 1) * (n + 2)) / 2;

        // Calculate actual sum of given roll numbers
        int actualSum = 0;
        for (int num : rollNumbers) {
            actualSum += num;
        }

        int missingNumber = totalSum - actualSum;
        System.out.println("Missing number: " + missingNumber);

        scanner.close();

	}

}
