package com.codegnan.arrays;

import java.util.Scanner;

public class RotateStudentIDsLeft {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input: number of students
        System.out.print("Enter the number of student IDs: ");
        int n = scanner.nextInt();

        int[] ids = new int[n];
        System.out.println("Enter the student IDs:");
        for (int i = 0; i < n; i++) {
            ids[i] = scanner.nextInt();
        }

        // Perform left rotation by 1 position
        int first = ids[0]; // store first element
        for (int i = 0; i < n - 1; i++) {
            ids[i] = ids[i + 1];
        }
        ids[n - 1] = first; // move first to last

        // Output result
        System.out.println("IDs after left rotation:");
        for (int id : ids) {
            System.out.print(id + " ");
        }

        scanner.close();

	}

}
