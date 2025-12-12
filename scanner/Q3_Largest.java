package com.scanner;

import java.util.Scanner;

public class Q3_Largest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter 3 numbers: ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();

		int big = a;
		if (b > big)
			big = b;
		if (c > big)
			big = c;

		System.out.println("Largest = " + big);
	}
}
