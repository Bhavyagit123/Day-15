package com.codegnan.arrays;

import java.util.Scanner;

public class TotalMarksOfThreeStudents {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input: marks of 3 students
        int[] marks = new int[3];
        System.out.println("Enter marks of three students:");
        for (int i = 0; i < 3; i++) {
            marks[i] = scanner.nextInt();
        }

        // Calculate total marks
        int total = 0;
        for (int m : marks) {
            total += m;
        }

        // Display result
        System.out.println("Total marks obtained: " + total);

        scanner.close();

	}

}
