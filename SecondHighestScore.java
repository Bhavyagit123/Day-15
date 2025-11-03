package com.codegnan.arrays;

import java.util.Scanner;

public class SecondHighestScore {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input: number of batsmen
        System.out.print("Enter the number of batsmen: ");
        int n = scanner.nextInt();

        int[] scores = new int[n];
        System.out.println("Enter the scores of each batsman:");
        for (int i = 0; i < n; i++) {
            scores[i] = scanner.nextInt();
        }

        // Initialize highest and second highest
        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        // Loop through scores
        for (int score : scores) {
            if (score > highest) {
                secondHighest = highest; // update second highest
                highest = score;          // update highest
            } else if (score > secondHighest && score != highest) {
                secondHighest = score;    // update only second highest
            }
        }

        if (secondHighest == Integer.MIN_VALUE) {
            System.out.println("There is no second highest score.");
        } else {
            System.out.println("Second highest score: " + secondHighest);
        }

        scanner.close();

	}

}
