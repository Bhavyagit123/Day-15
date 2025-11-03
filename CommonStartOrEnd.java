package com.codegnan.arrays;

import java.util.Scanner;

public class CommonStartOrEnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Input first route
        System.out.print("Enter number of stops in Route 1: ");
        int n1 = scanner.nextInt();
        int[] route1 = new int[n1];
        System.out.println("Enter stops for Route 1:");
        for (int i = 0; i < n1; i++) {
            route1[i] = scanner.nextInt();
        }

        // Input second route
        System.out.print("Enter number of stops in Route 2: ");
        int n2 = scanner.nextInt();
        int[] route2 = new int[n2];
        System.out.println("Enter stops for Route 2:");
        for (int i = 0; i < n2; i++) {
            route2[i] = scanner.nextInt();
        }

        // Check common start or end
        boolean common = (route1[0] == route2[0]) || (route1[n1 - 1] == route2[n2 - 1]);

        System.out.println("Common start or end: " + common);

        scanner.close();

	}

}
