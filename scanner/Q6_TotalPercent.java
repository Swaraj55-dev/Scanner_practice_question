package com.scanner;

import java.util.Scanner;

public class Q6_TotalPercent {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter marks of 5 subjects:");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int d = sc.nextInt();
		int e = sc.nextInt();

		int total = a + b + c + d + e;
		float per = total / 5f;

		System.out.println("Total = " + total);
		System.out.println("Percentage = " + per);
	}
}
