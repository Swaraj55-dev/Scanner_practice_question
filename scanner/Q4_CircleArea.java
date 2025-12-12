package com.scanner;

import java.util.Scanner;

public class Q4_CircleArea {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter radius: ");
		float r = sc.nextFloat();

		double area = 3.14 * r * r;

		System.out.println("Area = " + area);
	}
}
