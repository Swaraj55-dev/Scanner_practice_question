package com.scanner;

import java.util.Scanner;

public class Q10_MultiDiv {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter first number: ");
		int a = sc.nextInt();

		System.out.print("Enter second number: ");
		int b = sc.nextInt();

		System.out.println("Multiplication = " + (a * b));
		System.out.println("Division = " + (a / b));
	}
}
